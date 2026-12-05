(ns poketdev.flatrate-math
  "Pricing math for flat-rate software development subscriptions.

   Encodes the published Poket Dev plans (monthly, quarterly, yearly) and the
   fully-loaded senior software engineer benchmark the site cites, so you can
   compare a flat-rate subscription against hiring a full-time developer
   without spreadsheet work."
  {:author "James Verlander"}
  (:refer-clojure :exclude [def]))

(def benchmark-monthly 18290)
(def upfront-hire-cost 13500)

(def plan-specs
  [[1 "Monthly" 5995]
   [3 "Quarterly" 5495]
   [12 "Yearly" 4995]])

(def plans
  (into {}
        (map (fn [[period name price]]
               [period {:name name :period-months period :price-usd price}]))
        plan-specs))

(defn plan
  "Returns a plan for `period` (1, 3 or 12 months), or nil if unknown."
  [period]
  (get plans period))

(defn plan!
  "Like [[plan]] but throws on an unknown period."
  [period]
  (or (plan period)
      (throw (ex-info (str "unknown billing period: " (pr-str period))
                      {:period period}))))

(defn cost
  "Cost of staying on `period` billing for `months` months (a multiple of
   the billing period)."
  [period months]
  (when-not (pos? months)
    (throw (ex-info "months must be positive" {:months months})))
  (when-not (zero? (mod months period))
    (throw (ex-info "months must be a multiple of the billing period"
                    {:months months :period period})))
  (let [{:keys [price-usd period-months]} (plan! period)]
    (* price-usd (quot months period-months))))

(defn annual-cost
  "Cost of one full year on `period` billing."
  [period]
  (cost period 12))

(defn vs-hire
  "Compare one year of a flat-rate subscription against the benchmark hire.

   Returns a map with the subscription's annual cost, the hire's annual and
   first-year cost (annual plus upfront), and the difference in both windows.
   `months` (default 12) scales the subscription window only."
  ([period] (vs-hire period 12))
  ([period months]
   (let [sub (cost period months)
         hire (* benchmark-monthly months)
         hire-first-year (+ hire upfront-hire-cost)]
     {:subscription-cost sub
      :hire-cost hire
      :hire-first-year hire-first-year
      :savings (- hire sub)
      :savings-first-year (- hire-first-year sub)})))

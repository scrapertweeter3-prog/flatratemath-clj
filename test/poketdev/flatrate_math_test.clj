(ns poketdev.flatrate-math-test
  (:require [clojure.test :refer [deftest is testing]]
            [poketdev.flatrate-math :as fm]))

(deftest plans-data
  (is (= #{1 3 12} (set (keys fm/plans))))
  (is (= "Monthly" (:name (fm/plan 1))))
  (is (= 5995 (:price-usd (fm/plan 1))))
  (is (= 5495 (:price-usd (fm/plan 3))))
  (is (= 4995 (:price-usd (fm/plan 12))))
  (is (nil? (fm/plan 6))))

(deftest cost-math
  (is (= 71940 (fm/cost 1 12)))
  (is (= 5995 (fm/cost 1 1)))
  (is (= 10990 (fm/cost 3 6)))
  (is (= 16485 (fm/cost 3 9)))
  (is (= 4995 (fm/cost 12 12)))
  (is (thrown? Exception (fm/cost 3 5)))
  (is (thrown? Exception (fm/cost 1 0))))

(deftest annual-cost
  (is (= 71940 (fm/annual-cost 1)))
  (is (= 21980 (fm/annual-cost 3)))
  (is (= 4995 (fm/annual-cost 12))))

(deftest vs-hire-12-months
  (let [r (fm/vs-hire 12)]
    (is (= 4995 (:subscription-cost r)))
    (is (= 219480 (:hire-cost r)))
    (is (= 232980 (:hire-first-year r)))
    (is (= 214485 (:savings r)))
    (is (= 227985 (:savings-first-year r)))))

(deftest vs-hire-monthly-window
  (let [r (fm/vs-hire 1 3)]
    (is (= 17985 (:subscription-cost r)))
    (is (= 54870 (:hire-cost r)))
    (is (= 68370 (:hire-first-year r)))
    (is (= 36885 (:savings r)))
    (is (= 50385 (:savings-first-year r)))))

(deftest plan-bang
  (is (= 4995 (:price-usd (fm/plan! 12))))
  (is (thrown? Exception (fm/plan! 5))))

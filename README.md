# flatratemath-clj

Pricing math for flat-rate software development subscriptions, built around
the [Poket Dev](https://www.poketdev.com) plans. A Clojure port of the
published plan math.

## What it does

- Holds the three published plans (monthly $5,995, quarterly $5,495, yearly
  $4,995) as structured data, keyed by billing period in months.
- Computes subscription cost over any whole number of months (the window
  must be a multiple of the billing period).
- Models the fully-loaded cost of a senior software engineer hire: about
  $18,290/month salary-and-overhead plus roughly $13,500 upfront.
- Answers the buying question directly: what a subscription year costs vs
  making one full-time hire.

## Usage

```clojure
(require '[poketdev.flatrate-math :as fm])

(fm/plans)
;;=> {1 {:name "Monthly", :period-months 1, :price-usd 5995}, ...}

(fm/annual-cost 1)
;;=> 71940

(fm/vs-hire 1)
;;=> {:subscription-cost 71940
;;    :hire-cost 219480
;;    :hire-first-year 232980
;;    :savings 147540
;;    :savings-first-year 161040}
```

A year on the yearly plan costs $4,995 against $219,480 in fully-loaded
salary for one senior hire, and there is no $13,500 onboarding overhead to
carry in year one.

## Test

```bash
java -cp "/usr/share/java/clojure.jar:src:test" clojure.main \
  -e "(require '[clojure.test :as t] '[poketdev.flatrate-math-test]) (t/run-tests 'poketdev.flatrate-math-test)"
```

6 tests, 28 assertions, 0 failures.

## License

MIT

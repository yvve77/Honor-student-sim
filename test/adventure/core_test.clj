(ns adventure.core-test
  (:require [clojure.test :refer [deftest is testing]]
            [adventure.core :as core]))

(deftest canonicalize-test
  (testing "commands become lowercase keywords"
    (is (= [:go :north] (core/canonicalize "Go North!")))
    (is (= [:take :lab :coat] (core/canonicalize "take lab coat")))))

(deftest movement-test
  (testing "moving east from Dorm reaches Quad and costs energy"
    (let [state (core/go core/init-state :east)]
      (is (= :Quad (get-in state [:adventurer :location])))
      (is (= 9 (get-in state [:adventurer :energy])))))

  (testing "invalid movement does not cost energy"
    (let [state (core/go core/init-state :south)]
      (is (= :Dorm (get-in state [:adventurer :location])))
      (is (= 10 (get-in state [:adventurer :energy]))))))

(deftest coffee-and-nap-test
  (testing "coffee restores energy and leaves an empty cup"
    (let [state (-> core/init-state
                    (assoc-in [:adventurer :location] :Union)
                    (assoc-in [:adventurer :energy] 5)
                    (core/buy-coffee)
                    (core/drink-coffee))]
      (is (= 8 (get-in state [:adventurer :energy])))
      (is (contains? (get-in state [:adventurer :inventory]) :empty-cup))))

  (testing "nap restores energy in Dorm"
    (let [state (-> core/init-state
                    (assoc-in [:adventurer :energy] 2)
                    (core/nap))]
      (is (= 10 (get-in state [:adventurer :energy]))))))

(deftest garble-test
  (testing "high energy commands are not garbled"
    (is (= [:east] (core/garble core/init-state [:east])))))
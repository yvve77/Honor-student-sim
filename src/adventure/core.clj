(ns adventure.core
  (:require [clojure.string :as str]
            [clojure.core.match :refer [match]]))

;; # Adventure
;;
;; A starting point for the adventure project.  This runs as-is: you can walk
;; between the two rooms and quit.  Everything else is up to you.
;; See adventure.md for the requirements.

;; # The world





(def init-rooms
  {:Laundry {:desc "The place you wash your lab coat"
           :title "at laundry"
           :dir {:east :Dorm}
           :contents #{}}
   :Siebel {:desc "Siebel center for Computer Science"
              :title "at Siebel"
              :dir {:south :Dorm}
              :contents #{}}
    :Quad {:desc "Main Quad located in the center of the campus, connect to almost every place"
           :title "on Quad"
           :dir {:west :Dorm, :east :Foellinger, :north :Union, :south :Noyes}
           :contents #{}}
    :Union {:desc "A place to take a rest or... buy coffee!!"
           :title "in ILLINI Union"
           :dir {:south :Quad}
           :contents #{}}
    :Dorm {:desc "Your bed is calling you. Loudly."
       :title "in your dorm"
       :dir {:north :Siebel, :west :Laundry, :east :Quad}
       :contents #{:laptop :iclicker :lab-coat}}
    :Foellinger {:desc "A huge auditorium that contains huge lectures"
           :title "at Foellinger"
           :dir {:west :Quad}
           :contents #{}}
    :Noyes {:desc "Your chem course took place here"
           :title "at Noyes"
           :dir {:north :Quad, :south :Grainger}
           :contents #{}}
    :Grainger {:desc "Grainger library which every Grainger students love this place, you can charge your laptop"
           :title "at Grainger"
           :dir {:north :Noyes}
           :contents #{}}})

(def init-items
  {:raw-egg {:desc "This is a raw egg.  You probably want to cook it before eating it."
             :name "a raw egg"}})

(def init-adventurer
  {:location :Dorm
   :inventory #{}
   :tick 0
   :seen #{}})

(def init-state
  {:rooms init-rooms
   :items init-items
   :adventurer init-adventurer})

;; # Parsing

(defn canonicalize
  "Turn an input line into a vector of keywords.
  \"Go North!\" => [:go :north]"
  [input]
  (->> (str/split (str/lower-case input) #"[^a-z0-9]+")
       (remove str/blank?)
       (mapv keyword)))

;; # Actions
;;
;; Unlike the interaction MP, these actions print their output directly and
;; return only the new state.

(defn status
  "Say where the adventurer is.  Give the long description on the first visit."
  [state]
  (let [location (get-in state [:adventurer :location])
        room (get-in state [:rooms location])]
    (print (str "You are " (:title room) "."))
    (when-not (contains? (get-in state [:adventurer :seen]) location)
      (print (str " " (:desc room))))
    (println)
    (update-in state [:adventurer :seen] conj location)))

(defn go
  "Move in direction dir, if there is an exit that way."
  [state dir]
  (let [location (get-in state [:adventurer :location])
        dest (get-in state [:rooms location :dir dir])]
    (if (nil? dest)
      (do (println "You can't go that way.")
          state)
      (assoc-in state [:adventurer :location] dest))))

(defn quit [state]
  (println "Goodbye!")
  (assoc state :done true))

;; # Dispatch

(defn respond
  "Given a state and a canonicalized command, carry it out and return the new state."
  [state command]
  (match command
    [:north]       (go state :north)
    [:n]       (go state :north)
    [:go :north]   (go state :north)
    [:south]       (go state :south)
    [:s]       (go state :south)
    [:go :south]   (go state :south)
    [:east]       (go state :east)
    [:e]       (go state :east)
    [:go :east]   (go state :east)
    [:west]       (go state :west)
    [:w]       (go state :west)
    [:go :west]   (go state :west)
    ;; TODO: n/s/e/w, east, west, look, examine, inventory, take, drop, ...
    [:quit]        (quit state)
    :else          (do (println "I don't understand.") state)))

;; # Main loop

(defn -main
  "Initialize the adventure.  Run with `clojure -M:run`."
  [& args]
  (loop [state init-state]
    (let [state (status state)
          _ (println "What do you want to do?")
          _ (print "> ")
          _ (flush)
          line (read-line)]
      (if (nil? line)                   ; end of input (Ctrl+D)
        (quit state)
        (let [new-state (respond state (canonicalize line))]
          (when-not (:done new-state)
            (recur (update-in new-state [:adventurer :tick] inc))))))))

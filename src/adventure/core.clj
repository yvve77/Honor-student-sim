(ns adventure.core
  (:require [clojure.string :as str]
            [clojure.core.match :refer [match]]))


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
  {:laptop {:desc "Your laptop. The MP is open. It is not finished."
            :name "a laptop"}
    :iclicker {:desc "Your iclicker. You can use it to answer questions in class."
                :name "an iclicker"}
    :lab-coat {:desc "Your lab coat. You can wear it to the lab."
                :name "a lab coat"}
   })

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

(defn inventory
  "Print the adventurer's inventory."
  [state]
  (let [inv (get-in state [:adventurer :inventory])
        items (get state :items)]
    (if (empty? inv)
      (println "You are carrying nothing.")
      (do
        (println "You are carrying:")
        (doseq [item inv]
          (println "  " (:name (get items item)))))))
  state)


(defn stautus
  "Say where the adventurer is.  Give the long description on the first visit."
  [state]
  (let [location (get-in state [:adventurer :location])
        room (get-in state [:rooms location])]
    (print (str "You are " (:title room) "."))
    (when-not (contains? (get-in state [:adventurer :seen]) location)
      (print (str " " (:desc room))))
    (println)
    (update-in state [:adventurer :seen] conj location)))

(defn look
  "Look around the current room."
  [state]
  (let [location (get-in state [:adventurer :location])
        room (get-in state [:rooms location])]
    (println (:desc room))
    (when-not (empty? (:contents room))
      (println "You see:")
      (doseq [item (:contents room)]
        (println "  " (:name (get-in state [:items item]))))))
  state)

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
    [:quit]        (quit state)
    [:look]        (look state)
    [:i]           (inventory state)
    [:inventory]   (inventory state)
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

(-main)
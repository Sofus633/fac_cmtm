
1;;
2+3;;
(+);;

1.1;;
1.1 + 2.4;;
1.1 +. 2.4;;
(+.);;

int_of_float 3.1;;
float_of_int;;
float_of_int 2;;

true;;
true && false;;

"toto tata";;
"toto" ^ "tata";;

(function x -> x+1);;
((function x -> x) (function y -> y+1)) 2;;

(function 
  0 -> 0
  | x -> x-1) (3);;

let a = 3;;
(function x-> x+3)
let b = (function x-> x+.3.0);;

let rec fact = function
    0->1
    | n -> n* (fact (n-1));;

let add = function x -> function y -> x+y
(+);;
fact 5
(add 3 4);;
3 add 4;;
(+) 3 4;;
3+4;;

+ * ^

let f = function g -> g 2;;

f (function x -> x+1);;
f (function x -> "toto"^(string_of_int x));;
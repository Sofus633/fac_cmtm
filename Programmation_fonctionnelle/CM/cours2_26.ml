let f = (function x -> (function y -> x+y));;

f 2 3
let h = f 2;;
let h = (function x -> (function y -> x+y)) 2
let h = ( (function y -> 2+y));;

let h = (+) 2;;

let g = function f -> f 2 3;;

g f;;
g (+);;
g (function x -> (function y -> string_of_int x))

let f = function x ->
  let c = 3 in (
  let a = c+x in (a));; 

let f = function x ->
  let c = 3 in 
  let a = c+x in (a);;   


let j = function x ->
  let c = 3 in (function y -> y+c);; 

j "toto" 2;;

let k = function x -> (function 
    | 1 -> "un"
    | 2 when x<0 -> "deux"
    | y when x<0 -> string_of_int y
    | y -> "grand");;

k 3 1;;
k 3 2;;

function () -> ();;

let plus_grand_un = function n -> (function m -> 
  n>m+1
  );;

plus_grand_un 4 5;;  
plus_grand_un 7 5;; 

let string_of_val = function b -> (function a -> (function 
      n when b -> string_of_int n
      | n -> string_of_float a
  )) 
let string_of_val = function 
      true -> (function _ -> (function n -> string_of_int n))
    | false -> (function a -> (function _ -> string_of_float a));;

string_of_val true 3.5 3;;
string_of_val false 3.5 3;;

"upec" =="upec";;
"upec" ="upec";;
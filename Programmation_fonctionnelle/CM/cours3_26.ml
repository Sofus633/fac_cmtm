let carre = function x -> x *. x

let ajout_num = function s -> function n ->
    s ^ "_" ^ (string_of_int n)

let distance = function x1 -> function y1 -> function x2 -> function y2 ->
    let x = x2 -. x1 in
    let y = y2 -. y1 in
    sqrt (x*.x +. y*.y)
  
let distance x1 y1 x2 y2 =
    let x = x2 -. x1 in
    let y = y2 -. y1 in
    sqrt (x*.x +. y*.y)    ;;

distance 0.0 2.0 2.0 1.0;;
distance 0.0 4.0 0.0 0.0;;

let appartientDisque = function x -> function y -> function r ->
    distance 0.0 0.0 x y < r

let sgn = function    
  | x when x>0.0 -> 1
  | 0.0 -> 0
  | _ -> -1 ;;

sgn 2.5;;
    
let abs = function x->
  x *. (float_of_int (sgn x));;

abs (-67.0);;

abs   (-67.0);;

let calc = function a -> function 
    | b when a mod b =0 -> -1
    | b when b mod a =0 -> 1
    | _ -> 0

let f = function n  -> function s -> function 
  | true -> (string_of_int (n)) ^s
  | _ -> "";;
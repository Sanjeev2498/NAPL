let prices = [ 250.0; 480.0; 120.0; 300.0 ]

printfn "Total: %.2f" (List.sum prices)
printfn "Average: %.2f" (List.average prices)

let category price =
    match price with
    | value when value >= 400.0 -> "Costly"
    | value when value >= 200.0 -> "Moderate"
    | _ -> "Cheap"

prices |> List.iter (fun price -> printfn "%.2f: %s" price (category price))

let rec factorial (n: int) =
    match n with
    | 0 -> 1
    | _ -> n * factorial (n - 1)

printfn "factorial 5 = %d" (factorial 5)
printfn "factorial 0 = %d" (factorial 0)

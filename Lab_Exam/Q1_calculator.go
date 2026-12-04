package main

import "fmt"

func main() {
	var first, second float64
	var operator string

	fmt.Print("Enter two numbers and an operator: ")
	fmt.Scan(&first, &second, &operator)

	switch operator {
	case "+":
		fmt.Printf("%.2f\n", first+second)
	case "-":
		fmt.Printf("%.2f\n", first-second)
	case "*":
		fmt.Printf("%.2f\n", first*second)
	case "/":
		if second == 0 {
			fmt.Println("Cannot divide by zero")
		} else {
			fmt.Printf("%.2f\n", first/second)
		}
	default:
		fmt.Println("Invalid operator")
	}

	var n int
	fmt.Print("Enter an integer: ")
	fmt.Scan(&n)

	for i := 1; i <= 10; i++ {
		fmt.Printf("%d x %d = %d\n", n, i, n*i)
	}

	if n%2 == 0 {
		fmt.Println("Even")
	} else {
		fmt.Println("Odd")
	}
}

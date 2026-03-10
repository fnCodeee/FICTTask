package main 
import "fmt"

func main() {
	var stack []int

    // Push
    stack = append(stack, 10)
    stack = append(stack, 20)
    stack = append(stack, 30)

    fmt.Println(stack) // [10 20 30]

    // Pop
    top := stack[len(stack)-1]
    stack = stack[:len(stack)-1]

    fmt.Println("Pop:", top)   // 30
    fmt.Println(stack)         // [10 20]
}
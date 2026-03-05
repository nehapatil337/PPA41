# Recursive implementation

def fib_recursive(n):
    if n <= 1:
        return n
    return fib_recursive(n - 1) + fib_recursive(n - 2)



# Non-recursive (iterative) implementation

def fib_iterative(n):
    if n <= 1:
        return n
    a, b = 0, 1
    for _ in range(2, n + 1):
        a, b = b, a + b
    return b




n = 3  

print("=== Fibonacci Calculation ===")
print(f"Recursive Fibonacci for n={n}: {fib_recursive(n)}")
print(f"Iterative Fibonacci for n={n}: {fib_iterative(n)}")


# Complexity Analysis

print("\n=== Time and Space Complexity Analysis ===")
print("Recursive Method:")
print("  • Time Complexity  : O(2^n)")
print("  • Space Complexity : O(n)  (due to recursion stack)")
print("Iterative Method:")
print("  • Time Complexity  : O(n)")
print("  • Space Complexity : O(1)  (constant space)")



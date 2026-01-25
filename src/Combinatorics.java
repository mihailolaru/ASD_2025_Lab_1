public class Combinatorics {

    public long factorial(int number) {
        if (number == 0 || number == 1) {
            return 1;
        }
        return number * factorial(number - 1);
    }

    public long combinations(int totalElements, int subsetSize) {
        // Formula: n! / (m! * (n-m)!)
        return factorial(totalElements) / (factorial(subsetSize) * factorial(totalElements - subsetSize));
    }

    public long arrangements(int totalElements, int subsetSize) {
        // Formula: n! / (n-m)!
        return factorial(totalElements) / factorial(totalElements - subsetSize);
    }
}
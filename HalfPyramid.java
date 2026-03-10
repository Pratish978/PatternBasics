public class HalfPyramid{
    public static void main(String[] args) {
        int n = 4;

        for(int i=1;i<=n;i++){//Outer Loop
            for(int j=1;j<=i;j++){//Inner Loop
                System.out.print(j);//Prints the value of j in half Pyramid pattern.
            }
            System.out.println("");//Prints the new line
        }
    }
}

//Dry run:-

/*
for i=1    i<=n=4   True :-   for j=1   j<=i=1   True :- 1  j++ 2  j<=i=1   False :- New Line i++  Final Output :- 1
for i=2    i<=n=4   True :-   for j=1   j<=i=2   True :- 1  j++ 2  j<=i=2   True :- 2  j++ 3  j<=i=2   False :- New Line i++  Final Output :- 12
for i=3    i<=n=4   True :-   for j=1   j<=i=3   True :- 1  j++ 2  j<=i=3   True :- 2  j++ 3  j<=i=3   True :- 3  j++ 4  j<=i=3   False :- New Line i++  Final Output :- 123
for i=4    i<=n=4   True :-   for j=1   j<=i=4   True :- 1  j++ 2  j<=i=4   True :- 2  j++ 3  j<=i=4   True :- 3  j++ 4  j<=i=4   True :- 4  j++ 5  j<=i=4   False :- New Line i++  Final Output :- 1234
for i=5    i<=n=4   False :- Loop Ends
*/


//Output:-

/*

1
12
123
1234

*/
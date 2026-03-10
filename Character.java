public class Character{
    public static void main(String[] args) {
        int n=4;
        char ch='A';

        for(int i=1;i<=n;i++){//Outer loop
            for(int j=1;j<=i;j++){//Inner loop
                System.out.print(ch);//Prints the character in half Pyramid pattern.
                ch++;//Increments the character by 1 in each iteration of the inner loop.
            }
            System.out.println(" ");//Prints the new line
        }
    }
}

//Dry run :-

/*

for i=1    i<=n=4   True :-   for j=1   j<=i=1   True :- A  ch++ B  j++ 2  j<=i=1   False :- New Line i++  Final Output :- A
for i=2    i<=n=4   True :-   for j=1   j<=i=2   True :- B  ch++ C  j++ 2  j<=i=2   True :- C  ch++ D  j++ 3  j<=i=2   False :- New Line i++  Final Output :- BC
for i=3    i<=n=4   True :-   for j=1   j<=i=3   True :- D  ch++ E  j++ 2  j<=i=3   True :- E  ch++ F  j++ 3  j<=i=3   True :- F  ch++ G  j++ 4  j<=i=3   False :- New Line i++  Final Output :- DEF
for i=4    i<=n=4   True :-   for j=1   j<=i=4   True :- G  ch++ H  j++ 2  j<=i=4   True :- H  ch++ I  j++ 3  j<=i=4   True :- I  ch++ J  j++ 4  j<=i=4   True :- J  ch++ K  j++ 5  j<=i=4   False :- New Line i++  Final Output :- GHIJ
for i=5    i<=n=4   False :- Loop Ends           

*/

//Output:-

/*

A
BC
BEF
GHIJ

*/
public class InvertedPattern{
    public static void main(String[] args) {

        int n=4;

        for(int i=1;i<=n;i++){//Outer loop
            for(int j=1;j<=n-i+1;j++){//Inner Loop
                System.out.print("*");//Prins the star
            }
        System.out.println("");//Prints the new line
        }
    }
}

//Dry run:-

/*

for i=1    i<=n=4    True :-   for j=1   j<=n-i+1=4-1+1=4   True :-  *   j++ 2   j<=n-i+1=4-1+1=4   True :-  *  j++ 3   j<=n-i+1=4-1+1=4   True :-  *  j++ 4   j<=n-i+1=4-1+1=4   True :-  *  j++ 5   j<=n-i+1=4-1+1=4   False :- New Line i++  Final Output :- ****
for i=2    i<=n=4    True :-   for j=1   j<=n-i+1=4-2+1=3   True :-  *   j++ 2   j<=n-i+1=4-2+1=3   True :-  *  j++ 3   j<=n-i+1=4-2+1=3   True :-  *  j++ 4   j<=n-i+1=4-2+1=3   False :- New Line i++  Final Output :- ***
for i=3    i<=n=4    True :-   for j=1   j<=n-i+1=4-3+1=2   True :-  *   j++ 2   j<=n-i+1=4-3+1=2   True :- *   j++ 3   j<=n-1+1=4-3+1=2   False :- New Line i++  Final Output :- **
for i=4    i<=n=4    True :-   for j=1   j<=n-i+1=4-4+1=1   True :-  *   j++ 2   j<=n-i+1=4-4+1=1   False :- New Line i++  Final Output :- *
for i=5    i<=n=4    False :- Loop Ends 

*/

//Output :- 
 
/*

****
***
**
*

*/

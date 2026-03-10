public class Intro{
    public static void main(String[] args) {
        for(int i=1;i<=4;i++){ //Outer loop
            for(int j=1;j<=i;j++){//Inner Loop
                System.out.print("*");//Prins the star
            }
        System.out.println("*");//Prints the new line
        }
    }
}

//Dry RUN:- Dry run means to run the code in mind without actually running it on the computer. 

/*

i=1       i<=4  True :-    j=1     j<=i   True :-     *   j++ 2     j<=i   False :-    New Line i++   Final output :-*
i=2       i<=4  True :-    j=1     j<=i   True :-     *   j++ 2     j<=i   True :-     *   j++ 3     j<=i   False :-    New Line i++   Final output :- **
i=3       i<=4  True :-    j=1     j<=i   True :-     *   j++ 2     j<=i   True :-     *   j++ 3     j<=i   True :-     *   j++ 4     j<=i   False :-    New Line i++   Final output :- ***
i=4       i<=4  True :-    j=1     j<=i   True :-     *   j++ 2     j<=i   True :-     *   j++ 3     j<=i   True :-     *   j++ 4     j<=i   True :-     *   j++ 5     j<=i   False :-    New Line i++   Final output :- ****
i=5       i<=4  False :-    Loop Ends 
*/

//Output:-

/*

*
**
***
****

*/ 

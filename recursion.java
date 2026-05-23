public class recursion {
    public static void main(String [] args){
        
    }
    

    public static int fib(int n){
        if(n < 2){
            return n;
        }
        return fib(n-1) + fib(n-2);
    }


    public static void seqoffib(){
        for(int i=0;i<=10;i++){
            System.out.print(fib(i)+" ");
        }
    }


    public static void printnum(int n){
        if(n == 11){
            return;
        }
        System.out.print(n+" ");
        printnum(n+1);
    }

    public static int fact(int n){
        if(n <=1){
            return n;
        }
        return n *fact(n-1);
    }
    public static void factseq(){
        for(int i=0;i<10;i++){
            System.out.println("Factorial of "+i+" :- "+fact(i));
        }
    } 
    
    public static int sumdigits(int n) {                          
        if (n == 0) {
            return n; 
        }
        return (n % 10) + sumdigits(n / 10);    
    }
    //(n % 10) :- returns the last didgit of the given number
    //sumdigits(n / 10) : (recursion call) :- removes the last digit and the gives the remaining digits

    public static int pdigits(int n){
        if(n%10 == n ){
            return n; 
        }
        return (n%10) * pdigits(n/10);
    }
    
}
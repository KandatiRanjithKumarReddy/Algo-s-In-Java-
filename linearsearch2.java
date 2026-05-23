public class linearsearch2 {
    public static void main(String[] args) {
        String name = "ranjith";
        char target = 'R';
        System.out.println(linear(name, target));
        
    }
    public static Boolean linear(String name ,char target){
        if(name.length() == 0){
            return false;
        }
        for(int i=0;i<name.length();i++){
            if(name.charAt(i) == target ){
                return true;
            }
        }
        return false;
    }
    
}

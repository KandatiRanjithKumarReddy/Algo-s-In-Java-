public class linearsearch3 {
    public static void main(String[] args) {
        String name = "javadsa";
        char target = 'j';
        System.out.println(linear(name, target, 1,4));
    }
    public static Boolean linear(String name ,char target,int start,int end){
        if(name.length() == 0){
            return false;
        }
        for(int i=start;i<=end;i++){
            if(name.charAt(i) == target ){
                return true;
            }
        }
        return false;
    }
    
}

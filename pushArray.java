import java.util.*;
class pushArray{
    public static void main(String[] args){
        int n = 5;
        int index = 0;
        int pushed[] = {1,2,3,4,5};
        int popped[] = {4,5,3,2,1};
        Stack<Integer> s = new Stack<>();
        for(int i=0;i<n;i++){
            s.push(pushed[i]);
            if(s.peek()==popped[index]){
                s.pop();
                index++;
            }
        }
        for(int i=index;i<n;i++){
            if(s.peek()==popped[index]){
                s.pop();
                index++;
            }
        }
        if(s.isEmpty()){
            System.out.println("True");
        }
        else{
            System.out.println("False");
        }
         
    }
}

import java.util.Stack;
public class StackQ1 {
    public static void pushAtBottom(int data,Stack<Integer> s){
        if(s.isEmpty()){
            s.push(data);
            return;
        }
        int top=s.pop();
        pushAtBottom(data, s);
        s.push(top);
    }
    public static void reverse(Stack<Integer> s){
        if(s.isEmpty()){
            return;
        }
        int top=s.pop();
        reverse(s);
        pushAtBottom(top, s);
    }
    public static void main(String[] args) {
        Stack<Integer> s=new Stack<>();
        s.push(30);
        s.push(20);
        s.push(10);
        System.out.println(s);
        pushAtBottom(4,s);
        System.out.println(s);
        reverse(s);
        System.out.println(s);

    }
    
}

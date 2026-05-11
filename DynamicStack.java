

class MyStack
{
    int capacity=2;
    int Stack[]=new int[capacity];
    int top=0;
    public void push(int data)
    {
        if(Stack.length==top)
        {
            expand();
        }
        else{
            Stack[top]=data;
            top++;
        }
    }
    private void expand() {
        int newStack[]=new int[capacity*2];
        System.arraycopy(Stack,0, newStack, 0, Stack.length);
        Stack=newStack;
        capacity=capacity*2;
    }
    private void shrink()
    {
        if(top<=(capacity/2)/2)
        {
            int newStack[]=new int[capacity/2];
            System.arraycopy(Stack,0, newStack, 0, top);
            Stack=newStack;
            capacity=capacity/2;
        }
    }
    public void pop()
    {
        if(top==0)
        {
            System.out.println("Stack is empty");
        }
        else{
            int data;
            top--;
            data=Stack[top];
            System.out.println("Popped element is "+data);
            shrink();
        }
    }
    public void peek()
    {
        if(top==0)
        {
            System.out.println("Stack is empty");
        }
        else
        {
            int data;
            data=Stack[top-1];
            System.out.println("Top element is "+data);
        }
    }
    public void show()
    {
        for(int n : Stack)
        {
            System.out.print(n+" ");
        }
        System.out.println();
    }
}


class DynamicStack{
    public static void main(String[] args) 
    {
        MyStack s=new MyStack();
        s.push(10);
        s.show();
        s.push(20);
        System.out.println("Size of Stack:"+s.top);
        s.show();

    }
}
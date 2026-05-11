

class MyStack
{
    int Stack[]=new int[10];
    int top=0;
    public void push(int data)
    {
        if(Stack.length==top)
        {
            System.out.println("Stack is full");
        }
        else{
            Stack[top]=data;
            top++;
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
    }
}


class STACK{
    public static void main(String[] args) 
    {
        MyStack s=new MyStack();
        s.push(10);
        s.push(20);
        s.push(24);
        s.push(30);
        s.push(40);
        s.push(50);
        s.peek();
        s.show();
        System.out.println();
        System.out.println("Size of Stack:"+s.top);
        s.pop();

    }
}
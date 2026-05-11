class MyQueue
{
    int Quenue[]=new int[5];
    int rear=0;
    int front=0;
    int size=0;
    public void insert(int data)
    {
        if(size==Quenue.length)
        {
            System.out.println("Queue is full");
        }
        else
        {
            Quenue[rear]=data;
            rear=(rear+1)%Quenue.length;
            size++;
        }
    }
    public void remove()
    {
        if(size==0)
        {
            System.out.println("Queue is empty");
        }
        else
        {
            int data=Quenue[front];
            System.out.println("Removed element is "+data);
            front=(front+1)%Quenue.length;
            size--;
        }
    }
    public void Show()
    {
        System.out.print("Elements: ");
        for(int i=0;i<size;i++)
        {
            System.out.print(Quenue[(front+i)%Quenue.length]+" ");
        }
        System.out.println();
    }
}
public class Queue
{
    public static void main(String[] args)
    {
        MyQueue q=new MyQueue();
        q.insert(10);
        q.Show();
        q.insert(20);
        q.Show();
        q.insert(30);
        q.Show();
        q.insert(40);
        q.Show();
        q.insert(50);
        q.Show();
        q.remove();
        q.Show();
        System.out.println("Size of queue is "+q.size);
    }
}
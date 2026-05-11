class LinkList
{
    Node head;
    public void insert(int data)
    {
        Node node=new Node();
        node.data=data;
        node.next=null;
        if(head == null)
        {
            head = node;
        }
        else
        {
            Node n=head;
            while(n.next!=null)
            {
                n=n.next;
            }  
            n.next=node;
        }
    }
    public void insertAtStart(int data)
    {
        Node node=new Node();
        node.data=data;
        node.next=head;
        head=node;
    }
    public void insertAt(int index, int data)
    {
        Node node=new Node();
        node.data=data;
        node.next=null;
        if(index==0)
        {
            insertAtStart(data);
        }
        else
        {
            Node n=head;
            for(int i=0;i<index-1;i++)
            {
                n=n.next;
            }
            node.next=n.next;
            n.next=node;
        }
    }
    public void deleteAt(int index)
    {
        if(index==0)
        {
            head=head.next;
        }
        else
        {
            Node n=head;
            for(int i=0;i<index-1;i++)
            {
                n=n.next;
            }
            n.next=n.next.next;
        }
    }
    public void show()
    {
        Node node=head;
        while(node.next!=null)
        {
            System.out.println(node.data);
            node=node.next;
        }
        System.out.println(node.data);
    }
    class Node
    {
        int data;
        Node next;
    }
}

class Linked_List 
{
    public static void main(String[] args)
    {
        LinkList list=new LinkList();
        list.insert(10);
        list.insert(20);
        list.insert(30);
        list.insertAtStart(5);
        list.insertAt(0, 15);
        list.deleteAt(2);
        list.show();
    }
}    
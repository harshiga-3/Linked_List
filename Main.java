
import java.util.*;

class Node{
    int data;
    Node next;
    Node(int x)
    {
        data=x;
        next=null;
    }
}
class Q{
    Node head=null;
    
    
    public void push(int x)
    {
        Node newnode=new Node(x);
        if(head==null)
        {
            head=newnode;
        }
        else{
           newnode.next=head;
           head=newnode;
            
        }
    }
    
    /*public void pop(){
        if(!isEmpty())
        {
            front=front.next;
        }
        
        if(front==null)
        {
            rear=null;
        }
    }
    
    public boolean isEmpty(){
        return front==null;
    }
    
    public void display(){
        Node temp=front;
        while(temp!=null)
        {
            System.out.println(temp.data);
            temp=temp.next;
        }
    }
    public void peek(){
        System.out.println(front.data);
    }*/
    
    public void remove(){
        Node curr=head;
        Node temp;
        while(curr!=null)
        {
            temp=curr;
            while(temp.next!=null)
            {
                if(temp.next.data==curr.data)
                {
                    temp.next=temp.next.next;
                }
                temp=temp.next;
            }
            
            curr=curr.next;
        }
    }
    
    
    
    public void display()
    {
        Node temp=head;
        while(temp!=null)
        {
            System.out.println(temp.data);
            temp=temp.next;
        }
    }
    
    
    public void remove_sort(){
        Node temp=head;
        
        while(temp!=null && temp.next!=null)
        {
            if(temp.data==temp.next.data)
            {
                temp.next=temp.next.next;
            }
            else{
            temp=temp.next;
            }
        }
    }
    
}
public class Main
{
	public static void main(String[] args) {
	Q q=new Q();
q.push(30);
q.push(50);
q.push(60);
q.push(60);
q.push(60);
q.remove_sort();
q.display();
	}
}

class Node{
    int data;
    Node next;

    Node(int val)
    {
        data=val;
        next=null;
    }
}

public class insertBeginning{
  public static void display(Node head)
  {
    if(head == null)
    {
        System.out.println("LinkedList is Empty");
    }
    else{
        Node temp=head;
        while(temp!=null)
        {
            System.out.print(temp.data +" -> ");
            temp=temp.next;
        }
        System.out.println("null");
    }
  }

  public static Node insertionBegin(Node head, int val)
  {
     Node temp=new Node(val);
     temp.next=head;
     head=temp;
     return head;
  }


  public static Node insertionEnd(Node head , int val)
  {
    Node temp=new Node(val);
    Node temp1=head;
    while(temp1.next!=null)
    {
        temp1=temp1.next;
    }
    temp1.next=temp;


    return head;

  }

  public static Node insertionatSpecificPos(Node head, int val , int pos)
  {
    Node temp=new Node(val);
    if(head==null)
    {
        head=temp;
    }

    if(pos==1)
    {
        head=insertionBegin(head, val);
        return head;
    }
     Node temp1=head;
     int count=1;
     while(temp1.next!=null)
     {
        count++;
        if(count==pos)
        {
            Node temp2=temp1.next;
            temp1.next=temp;
            temp.next=temp2;
            break;
        }
        temp1=temp1.next;
     }

     if(temp1.next==null)
     {
        temp1.next=temp;
     }

    return head;
  }

  public static Node insertionMiddle(Node head , int val)
  {
    Node temp=new Node(val);
    if(head==null)
    {
        System.out.println("There are no elements in the list");
    }
    int pos=0;
    Node temp1=head;
    while(temp1.next!=null)
    {
        pos++;
        temp1=temp1.next;
    }

    pos=pos/2;
    temp1=head;
    int count=0;
    while(temp1.next!=null)
    {

        if(count==pos)
        {
            temp.next=temp1.next;
            temp1.next=temp;
            break;
        }
        count++;
        temp1=temp1.next;
    }

    return head;
  }


  public static Node deleteFront(Node head)
  {
    if(head==null)
    {
        System.out.println("There are no elements in the list");
    }
    Node temp=head;
    temp=temp.next;
    head=temp;
   

    return head;
    
  }

  public static Node deleteLast(Node head)
  {
      if(head==null)
    {
        System.out.println("There are no elements in the list");
    }
    Node temp1=null;
    Node temp=head;
    while(temp.next!=null)
    {
        temp1=temp;
        temp=temp.next;
    }

   
    temp1.next=null;
    

    return head;
  }


  public static Node deleteByValue(Node head, int val)
  {
    if(head==null)
    {
        System.out.println("There are no elements to delete from the list");
    }
    Node temp=head;
    while(temp.next!=null)
    {
        if(temp.next.data==val)
        {
            temp.next=temp.next.next;
            break;
        }
        temp=temp.next;
    }

    return head;
  }

  public static Node deleteBySpecificPos(Node head, int pos)
  {
    if(head==null)
    {
        System.out.println("There are no elements to delete from the list");
    }
    if(pos==1)
    {
        head=deleteFront(head);
    }
    else{
        Node temp=head;
        int count=1;
        while(temp.next!=null)
        {
            count++;
            if(count==pos)
            {
                temp.next=temp.next.next;
                break;
            }
            
            temp=temp.next;
        }

         if(temp.next==null && count==pos)
            {
                head = deleteLast(head);
            }
        else{
            System.out.println("Enter the elements pos within the range");
            }

       
    }

    

    return head;
  }

     public static boolean elementSearch(Node head,int num)
    {
        Node temp = head;
        while(temp != null)
        {
            if(temp.data == num)
            {
                return true;
            }
            temp = temp.next;
        }
        return false;
    }

    public static Node revList(Node head)
    {
        
      if(head==null)
       {
         System.out.println("There are no elements to delete from the list");
       }
       Node temp=null;
       Node temp1=head;
       Node temp2=null;
       while(temp1!=null)
       {
        temp2=temp1.next;
        temp1.next=temp;
        temp=temp1;
        temp1=temp2;
       }
       head=temp;

       return head;
    }




    public static void main(String[] args) {
        Node head=null;

        head=insertionBegin(head,30);
        head=insertionBegin(head,20);
        head=insertionBegin(head,10);
        head=insertionEnd(head, 40);
        head=insertionatSpecificPos(head,25,3);
        head=insertionMiddle(head, 28);
        head=insertionMiddle(head, 26);
        head=deleteFront(head);
        head=deleteLast(head);
        head=deleteByValue(head,26);
        head=deleteBySpecificPos(head,3);
        head=revList(head);
       
        display(head);
        
        
    }

}

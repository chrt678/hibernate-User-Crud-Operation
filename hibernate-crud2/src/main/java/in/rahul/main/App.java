package in.rahul.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import in.rahul.main.entities.User;

public class App 
{
    public static void main( String[] args )
    {
        
    	Configuration cfg=new Configuration();
    	cfg.configure("/in/rahul/config/hibernate.cfg.xml");
    	
    	
    	SessionFactory sessionFactory=cfg.buildSessionFactory();
    	Session session=sessionFactory.openSession();
    	Transaction transaction=session.beginTransaction();
    	
    /*	........................insertion................
      
      User user1=new User();
		user1.setName("Prince Kumar");
		user1.setEmail("prince@gmail.com");
		user1.setGender("Male");
		user1.setCity("kanpur");
    	
    	try
    	{
    		session.save(user1);
    		transaction.commit();
    		System.out.println("user inserted successfully");
    	}
    	catch(Exception ae)
    	{
    		transaction.rollback();
    		ae.printStackTrace();
    		System.out.println("user insertion failed");
    	}
    	
    	*/
    	//........................select............................
  /*  try
    {
    User user=	session.get(User.class, 1L);
    if(user!=null)
    {
    	System.out.println(user.getName());
        System.out.println(user.getEmail());
        System.out.println(user.getGender());
        System.out.println(user.getCity());
    }
    else
    {
    	System.out.println("user not found");
    }
    }
    catch(Exception ae)
    {
    	System.out.println("user not found");
      ae.printStackTrace();    	
    }
    */
    	
    //.................updation...........................................
    	
  /* User user= session.get(User.class, 1L);
   
   user.setCity("gautam Buddh Nagar");
   try
   {
	 session.saveOrUpdate(user);
	 transaction.commit();
	 System.out.println("user updated successfully");
   }
   catch(Exception ae)
   {
	   transaction.rollback();
	   ae.printStackTrace();
	   System.out.println("user updation failed");
   }
   */
    	
    //................... ..  deletion.......................................................	
  User user= session.get(User.class, 1L);
    	try
    	{
    		session.delete(user);
    		transaction.commit();
    		System.out.println("user deleted successfully");
    	}
    	catch(Exception ae)
    	{
    		System.out.println("user deletion failed");
    		transaction.rollback();
    		ae.printStackTrace();
    	}
   
    }
}

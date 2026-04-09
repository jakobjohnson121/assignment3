
import TreePackage.*;
import java.io.*;
import java.util.*;


    
public class Identifiers
{

    public static void main(String args[])
    {


        String fileName = getFileName();
        System.out.println();
        
        BinarySearchTree<String> unique = getPossibleIds(fileName);
        
        Iterator<String> myIter = unique.getInorderIterator();
        while(myIter.hasNext() == true)
        {
            System.out.println(myIter.next());
        }
    }
   
    /**
     * Get the possible identifiers from the file.
     *
     * @return    A tree of possible identifiers from the file.
     */
    private static BinarySearchTree<String> getPossibleIds(String theFileName)
    {
        Scanner input;
        String inString = "";
        BinarySearchTree<String> possible = new BinarySearchTree<String>();
        
        try
        {
            input = new Scanner(new File(theFileName ) );

            String delims = " \t\n\r#@!{}+-*/;=";
            
            while(input.hasNextLine() == true)
            {
                String myLine = input.nextLine();
                // System.out.println("testing line " + myLine); 
                
                StringTokenizer st = new StringTokenizer(myLine, delims);
                // add to tree
                while(st.hasMoreTokens() == true)
                {
                    String tempTok = st.nextToken();
                    possible.add(tempTok);
                }
            }
        }
        catch(IOException e)
        {
            System.out.println("There was an error with System.in");
            System.out.println(e.getMessage());            
        }
            
        return possible;
                                    
    }
       
    private static String getFileName()
    {
        Scanner input;
        String inString = "data.txt";
        
        try
        {
            input = new Scanner(System.in);
            
            System.out.println("Please enter the name of the file:");
            inString = input.next();            
        }
        catch(Exception e)
        {
            System.out.println("There was an error with System.in");
            System.out.println(e.getMessage());
            System.out.println("Will try the default file name data.txt");
        }
            
        return inString;
                                    
    }
}

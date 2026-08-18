//Valid_Paranthesis

public class Valid_Parenthesis
{
	public static void main(String[] args) {
		boolean result = isValidParenthesis("())()");
	    System.out.println(result);
	}
	
	public static boolean isValidParenthesis(String input)
    {
        int balance =0;
        for (char c: input.toCharArray())
        {
            if(c=='(')
            {
                balance++;
            }
            if(c==')')
            {
                balance--;
                if(balance<0)
                {
                    return false;
                }
               
            }
            
        }
        
        return balance==0;
        
    }
}

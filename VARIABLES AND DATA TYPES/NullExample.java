/*String name = null; The variable name does not refer to any string object.
if (name == null) This checks whether name contains no object reference.
If the condition is true, this statement executes: System.out.println("Name is not available");
The else block executes only when name contains a valid string.
*/

class NullExample 
{
    public static void main(String[] args) 
    {
        String name = null;

        if (name == null) 
            {
            System.out.println("Name is not available");
        } 
        else 
            {
            System.out.println(name);
        }
    }
}
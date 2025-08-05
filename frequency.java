import java.util.*;
class frequencies
{
    static Scanner sc=new Scanner(System.in);
    public static void solve(String str)
    {
        String res=" ";
        str=str.toLowerCase();
        char[] newstr=str.toCharArray();
        for (int i=0;i<newstr.length;i++)
        {
            if (newstr[i]==' ')
                continue;
            int count=1;
            for (int j=i+1;j< newstr.length;j++)
            {
                if(newstr[j]==newstr[i])
                {
                    count++;
                    newstr[j]=' ';
                }

            }
            System.out.println(newstr[i]+"- "+count);
        }


    }

    public static void main(String[] args) {
        System.out.println("enter the string:");
        String str=sc.nextLine();
        solve(str);
    }
}

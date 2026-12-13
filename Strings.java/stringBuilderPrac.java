public class stringBuilderPrac 
{

    public static void main(String[] args) 
    {
        StringBuilder sb= new StringBuilder("java");
        sb.append(" programming");
        System.out.println(sb);

        sb.reverse();
        System.out.println(sb);
        sb.reverse();
        System.out.println(sb);

        sb.setCharAt(2, 'b');
        System.out.println(sb);
        sb.deleteCharAt(2);
        System.out.println(sb);
    }

}

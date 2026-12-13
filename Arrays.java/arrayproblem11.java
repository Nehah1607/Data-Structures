public class arrayproblem11
{
    public static int removeDuplicates(int[] arr)
    {
        int j = 0;

        for(int i = 1; i < arr.length; i++)
        {
            if(arr[i] != arr[j])
            {
                j++;
                arr[j] = arr[i];
            }
        }

        return j + 1;
    }

    public static void main(String[] args)
    {
        int[] arr = {1, 1, 2, 2, 3, 3, 4};

        int count = removeDuplicates(arr);

        for(int i = 0; i < count; i++)
        {
            System.out.print(arr[i] + " ");
        }
    }
}

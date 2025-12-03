import java.util.HashMap;
import java.util.Map;
import java.util.Set;

class Solution3623 {
    public static void main(String[] args) {
         int[][] points = { { 1, 0 }, { 2, 0 }, { 3, 0 }, { 2, 2 }, { 3, 2 } };
        // int[][] points = { { 0, 0 }, { 1, 0 }, { 0, 1 }, { 2, 1 } };
        //int[][] points = { { 50, -41 }, { 64, -66 }, { -45, -41 }, { -58, 10 }, { 25,10 } };
        //int[][] points = { { -73, -72 }, { -1, -56 }, { -92, 30 }, { -57, -89 }, { -19, -89 }, { -35, 30 }, { 64, -72 } };
        // System.out.println(points.length);
        // System.out. println(combine(4, 5));
        // Map<Integer, Integer> map = getMap(points);
        System.out.println(countTrapezoids(points));
        // System.out.println(map);
    }

    public static int countTrapezoids(int[][] points) {
        Map<Integer, Integer> map = getMap(points);
        Set<Integer> keySet = map.keySet();
        int result = 0;
        // int count = 0;
        if (map.size() == 1|| map.size() == 0) {
            return 0;
        }
        Integer[] keys = keySet.toArray(new Integer[0]);
        int len=keys.length;
        int[] nums = convert(map);
        System.out.print("valid nums:");
        ArrayUtils.show(nums);
        int tmp=0;
        for(int i=0;i<=len-2;i++){
           for(int j=i+1;j<=len-1;j++){
            System.out.println("num[i]:"+nums[i]+" nums[j]:"+nums[j]);
            tmp=nums[i]*nums[j];
            result+=tmp;
           }
        }
        return result;
    }

    public static int[] convert(Map<Integer, Integer> map) {
        Set<Integer> keySet = map.keySet();
        int len = keySet.size();
        int[] nums = new int[len];
        int idx=0;
        for (Integer key : keySet) {
            nums[idx++] = combine(2, map.get(key));
        }

        return nums;
    }

    public static Map<Integer, Integer> getMap(int[][] points) {
        Map<Integer, Integer> map = new HashMap<>();
        int len = points.length;
        int len2 = points[0].length;
        int x = 0;
        int y = 0;
        Integer count = 0;
        for (int i = 0; i < len; i++) {
            x = points[i][0];
            y = points[i][1];
            // System.out.println(x +" "+ y);
            count = map.get(y);
            if (count == null) {
                map.put(y, 1);
            } else {
                map.put(y, count + 1);
            }

        }

        // System.out.println(map);
        Map<Integer, Integer> resultMap = new HashMap<>();
        Set<Integer> keySet = map.keySet();
        for (Integer key : keySet) {
            if (map.get(key).intValue() == 1) {
                continue;
            }
            resultMap.put(key, map.get(key));
        }
        System.out.println("valid map:" + resultMap.size());
        return resultMap;
    }

    public static int combine(int n, int m) {
        int result = 1;
        result = permutation(n, m) / factor(n);
        return result;
    }

    public static int permutation(int n, int m) {
        int sum = 1;
        for (int i = m; i >= m - n + 1; i--) {
            sum = sum * i;
        }
        return sum;
    }

    public static int factor(int n) {
        int sum = 1;
        for (int i = n; i >= 1; i--) {
            sum = sum * i;
        }
        return sum;
    }

}
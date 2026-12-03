class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
      Arrays.sort(nums1);
      Arrays.sort(nums2);
      
      List<Integer> l1 = new ArrayList<>();
        for(int i =0;i<nums1.length;i++){
            for(int j =0;j<nums2.length;j++){
                if(nums1[i]==nums2[j]){
                    l1.add(nums1[i]);
                }
            }
        }
        for (int i =0;i<l1.size();i++){
            for(int j = l1.size() -1; j > i; j--){ 
                if(l1.get(i).equals(l1.get(j))){
                    l1.remove(j);
                }
            }
        }
        int arr []=new int [l1.size()];
        for(int i =0;i<l1.size();i++){
            arr[i]=l1.get(i);
        }
        return arr;
    }
}
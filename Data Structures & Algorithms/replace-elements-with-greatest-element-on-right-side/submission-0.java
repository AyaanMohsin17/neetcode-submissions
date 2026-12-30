class Solution {
    public int[] replaceElements(int[] arr) {
        int max=0;
        for(int i=0;i<arr.length;i++){
            int k=0;
            if(i+1!=arr.length){
            max=arr[i+1];
            }
            for(int j=i+1;j<arr.length;j++){
                if(max<=arr[j]){max=arr[j];k=j;}
            }
            arr[i]=arr[k];
            

        }
        arr[arr.length-1]=-1;
        return arr;
    }
}
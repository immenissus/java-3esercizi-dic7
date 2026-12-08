package esercizio;

class Tavola{
    public void main(String[] args){
        int[] array1 ={1, 2 , 3 , 4 , 5 ,6 ,7,8,9,10};
        int[] array2 ={1, 2 , 3 , 4 , 5 ,6 ,7,8,9,10};
        for(int i=0; i<10; i++){
            for(int b=0; b<10; b++){
                System.out.print(array1[i] * array2[b] + "   ");
            }
            System.out.println();
        }
    }
}
public class Grid {
    public void drawGrid(int rank){

        // draw the grid
        // let r be rows, c be columns
        for (int r = 0; r < 15; r++) {
            for (int c = 0; c < 15; c++) {
                
                //for rank 0
                if(r >= 4 && r <= 10 && c >= 4 && c <= 10){
                    System.out.print("0  ");
                } 
                //for rank 1
                else if(r >= 3 && r <= 11 && c >= 3 && c <= 11){
                    if(rank >= 1)
                        System.out.print("1  ");
                    else
                        System.out.print("/  ");
                }
                //for rank 2
                else if(r >= 2 && r <= 12 && c >= 2 && c <= 12){
                    if(rank >= 2)
                        System.out.print("2  ");
                    else
                        System.out.print("/  ");
                }
                //for rank 3
                else if(r >= 1 && r <= 13 && c >= 1 && c <= 13){
                    if(rank >= 3)
                        System.out.print("3  ");
                    else
                        System.out.print("/  ");
                }
                //for rank 4
                else if(r >= 0 && r <= 14 && c >= 0 && c <= 14){
                    if(rank >= 4)
                        System.out.print("4  ");
                    else
                        System.out.print("/  ");
                }
            }
            System.out.println();
            System.out.println();
        }
    }
}
// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
public class Grid {
   private House[] houses;
   private Factory[] factories;

   public Grid(House[] var1, Factory[] var2) {
      this.houses = var1;
      this.factories = var2;
   }

   public void drawGrid(int var1) {
      for(int var2 = 0; var2 < 15; ++var2) {
         for(int var3 = 0; var3 < 15; ++var3) {
            if (var2 >= 4 && var2 <= 10 && var3 >= 4 && var3 <= 10) {
               if (this.houseAt(var2, var3) != -1) {
                  System.out.print("H  ");
               } else if (this.factoryAt(var2, var3) != -1) {
                  System.out.print("F  ");
               } else if (var2 == 7 && var3 == 7) {
                  System.out.print("@  ");
               } else {
                  System.out.print("0  ");
               }
            } else if (var2 >= 3 && var2 <= 11 && var3 >= 3 && var3 <= 11) {
               if (var1 >= 1) {
                  if (this.houseAt(var2, var3) != -1) {
                     System.out.print("H  ");
                  } else if (this.factoryAt(var2, var3) != -1) {
                     System.out.print("F  ");
                  } else {
                     System.out.print("1  ");
                  }
               } else {
                  System.out.print("X  ");
               }
            } else if (var2 >= 2 && var2 <= 12 && var3 >= 2 && var3 <= 12) {
               if (var1 >= 2) {
                  if (this.houseAt(var2, var3) != -1) {
                     System.out.print("H  ");
                  } else if (this.factoryAt(var2, var3) != -1) {
                     System.out.print("F  ");
                  } else {
                     System.out.print("2  ");
                  }
               } else {
                  System.out.print("X  ");
               }
            } else if (var2 >= 1 && var2 <= 13 && var3 >= 1 && var3 <= 13) {
               if (var1 >= 3) {
                  if (this.houseAt(var2, var3) != -1) {
                     System.out.print("H  ");
                  } else if (this.factoryAt(var2, var3) != -1) {
                     System.out.print("F  ");
                  } else {
                     System.out.print("3  ");
                  }
               } else {
                  System.out.print("X  ");
               }
            } else if (var2 >= 0 && var2 <= 14 && var3 >= 0 && var3 <= 14) {
               if (var1 >= 4) {
                  if (this.houseAt(var2, var3) != -1) {
                     System.out.print("H  ");
                  } else if (this.factoryAt(var2, var3) != -1) {
                     System.out.print("F  ");
                  } else {
                     System.out.print("4  ");
                  }
               } else {
                  System.out.print("X  ");
               }
            }
         }

         System.out.println();
         System.out.println();
      }

   }

   public int houseAt(int var1, int var2) {
      int var3 = -1;

      for(int var5 = 0; var5 < this.houses.length; ++var5) {
         int[] var4 = this.houses[var5].getCoordinates();
         if (var4[0] == var1 && var4[1] == var2) {
            var3 = var5;
         }
      }

      return var3;
   }

   public int factoryAt(int var1, int var2) {
      int var3 = -1;

      for(int var5 = 0; var5 < this.factories.length; ++var5) {
         int[] var4 = this.factories[var5].getCoordinates();
         if (var4[0] == var1 && var4[1] == var2) {
            var3 = var5;
         }
      }

      return var3;
   }
}

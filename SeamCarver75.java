package com.demshin.algorithms2;
import java.awt.Color;
import java.lang.Math;



public class SeamCarver75 {
   private Picture picture;
   private int[][] distMatrix;
   private short[][] from;
   public SeamCarver75(Picture picture) {
       from = new short[picture.width()][picture.height()];
       this.picture = picture;
       distMatrix = new int[picture.width()][picture.height()];
   }
   public Picture picture() { // current picture
       return this.picture;
   }                       
   public     int width() { // width  of current picture
       return picture.width();
   }                         
   public     int height() { // height of current picture
       return picture.height();
       
   }  
   
   public  double energy(int x, int y) { // energy of pixel at column x and row y in current picture
       if (x < 0 || y < 0 || x >= width() || y >= height()) throw new java.lang.IndexOutOfBoundsException();
       if (x == 0 || y == 0 || x == width()-1 || y == height()-1) return 195075;
       Color colorXBefore = picture.get(x-1, y);
       Color colorXAfter = picture.get(x+1, y);
       Color colorYBefore = picture.get(x, y-1);
       Color colorYAfter = picture.get(x, y+1);
       double rX = Math.pow(colorXAfter.getRed()-colorXBefore.getRed(), 2);
       double gX = Math.pow(colorXAfter.getGreen()-colorXBefore.getGreen(), 2);
       double bX = Math.pow(colorXAfter.getBlue()-colorXBefore.getBlue(), 2);
       double rY = Math.pow(colorYAfter.getRed()-colorYBefore.getRed(), 2);
       double gY = Math.pow(colorYAfter.getGreen()-colorYBefore.getGreen(), 2);
       double bY = Math.pow(colorYAfter.getBlue()-colorYBefore.getBlue(), 2);
       return rX+gX+bX+rY+gY+bY;
   }
   
   private  int energy1(int x, int y) { // energy of pixel at column x and row y in current picture
       if (x < 0 || y < 0 || x >= width() || y >= height()) throw new java.lang.IndexOutOfBoundsException();
       if (x == 0 || y == 0 || x == width()-1 || y == height()-1) return 195075;
       Color colorXBefore = picture.get(x-1, y);
       Color colorXAfter = picture.get(x+1, y);
       Color colorYBefore = picture.get(x, y-1);
       Color colorYAfter = picture.get(x, y+1);
       int rX = (int) Math.pow(colorXAfter.getRed()-colorXBefore.getRed(), 2);
       int gX = (int) Math.pow(colorXAfter.getGreen()-colorXBefore.getGreen(), 2);
       int bX = (int) Math.pow(colorXAfter.getBlue()-colorXBefore.getBlue(), 2);
       int rY = (int) Math.pow(colorYAfter.getRed()-colorYBefore.getRed(), 2);
       int gY = (int) Math.pow(colorYAfter.getGreen()-colorYBefore.getGreen(), 2);
       int bY = (int) Math.pow(colorYAfter.getBlue()-colorYBefore.getBlue(), 2);
       return rX+gX+bX+rY+gY+bY;
   }

   public   int[] findHorizontalSeam() { // sequence of indices for horizontal seam in current picture
       fillDistH();
       int[] seam = new int[width()];
       int h = height();
       int w = width();
       for (int i = 1; i < w; i++) {
           for (int j = 0; j < h; j++) {

               int im1j = 0;
               int im1jp1 = 0;
               int im1jm1 = 0;
               if (j == 0) {
                   im1j = distMatrix[i-1][j]+energy1(i-1, j);
                   im1jp1 = distMatrix[i-1][j+1]+energy1(i-1, j+1);
                   
                   
                   
                   if (distMatrix[i][j] > im1j) {
                       distMatrix[i][j] = im1j;
                       from[i][j] = (short) j;  
                   }
                   if (distMatrix[i][j] > im1jp1) {
                       distMatrix[i][j] = im1jp1;
                       from[i][j] = (short) (j+1);
                   }
               }
               else if (j == h-1) {
                   im1jm1 = distMatrix[i-1][j-1]+energy1(i-1, j-1);
                   im1j = distMatrix[i-1][j]+energy1(i-1, j);
                   if (distMatrix[i][j] > im1j) {
                       distMatrix[i][j] = im1j;
                       from[i][j] = (short) j;
                   }
                   if (distMatrix[i][j] > im1jm1) {
                       distMatrix[i][j] = im1jm1;
                       from[i][j] = (short) (j-1);
                   }
               }
               else {
                   im1jm1 = distMatrix[i-1][j-1]+energy1(i-1, j-1);
                   im1j = distMatrix[i-1][j]+energy1(i-1, j);
                   im1jp1 = distMatrix[i-1][j+1]+energy1(i-1, j+1);
                   if (distMatrix[i][j] > im1j) {
                       distMatrix[i][j] = im1j;
                       from[i][j] = (short) j;
                   }
                   if (distMatrix[i][j] > im1jm1) {
                       distMatrix[i][j] = im1jm1;
                       from[i][j] = (short) (j-1);
                   }
                   if (distMatrix[i][j] > im1jp1) {
                       distMatrix[i][j] = im1jp1;
                       from[i][j] = (short) (j+1);
                   }
               }

           }
       }
       int shortest = distMatrix[w-1][h-1];
       int shortestJ = h-1;
       for (int j = 0; j < h; j++) {
           if (distMatrix[w-1][j] < shortest) {
               shortest = distMatrix[w-1][j];
               shortestJ = j;
           }
       }
       int i = w-1;
       seam[w-1] = shortestJ;
       for (i = w-2; i > 0; i--) {
           seam[i] = from[i+1][seam[i+1]];
       }
       return seam;
   }    
      

   
   private void fillDistV() {
       int h = height();
       int w = width();
       for (int i = 0; i < w; i++) {
           distMatrix[i][0] = 0;
       }
       for (int i = 0; i < w; i++) {
           for (int j = 1; j < h; j++) {
               distMatrix[i][j] = Integer.MAX_VALUE;
           }
       }
   }
   
   private void fillDistH() {
       int h = height();
       int w = width();
       for (int j = 0; j < h; j++) {
           distMatrix[0][j] = 0;
       }
       for (int j = 0; j < h; j++) {
           for (int i = 1; i < w; i++) {
               distMatrix[i][j] = Integer.MAX_VALUE;
           }
       }
   }
   
   
   public   int[] findVerticalSeam() {
       
       fillDistV();
       int[] seam = new int[height()];
       int h = height();
       int w = width();
       for (int j = 1; j < h; j++) {
           for (int i = 0; i < w; i++) {
               int ijm1 = 0;
               int ip1jm1 = 0;
               int im1jm1 = 0;
               if (i == 0) {
                   ijm1 = distMatrix[i][j-1]+energy1(i, j-1);
                   ip1jm1 = distMatrix[i+1][j-1]+energy1(i+1, j-1);
                   
                   if (distMatrix[i][j] > ijm1) {
                       distMatrix[i][j] = ijm1;
                       from[i][j] = (short) i;
                   }
                   if (distMatrix[i][j] > ip1jm1) {
                       distMatrix[i][j] = ip1jm1;
                       from[i][j] = (short) (i+1); 
                   }
               }
               else if (i == w-1) {
                   im1jm1 = distMatrix[i-1][j-1]+energy1(i-1, j-1);
                   ijm1 = distMatrix[i][j-1]+energy1(i, j-1);
                   if (distMatrix[i][j] > ijm1) {
                       distMatrix[i][j] = ijm1;
                       from[i][j] = (short) i; 
                   }
                   if (distMatrix[i][j] > im1jm1) {
                       distMatrix[i][j] = im1jm1;
                       from[i][j] = (short) (i-1);
                   }
               }
               else {
                   ijm1 = distMatrix[i][j-1]+energy1(i, j-1);
                   im1jm1 = distMatrix[i-1][j-1]+energy1(i-1, j-1);
                   ip1jm1 = distMatrix[i+1][j-1]+energy1(i+1, j-1);
                   if (distMatrix[i][j] > ijm1) {
                       distMatrix[i][j] = ijm1;
                       from[i][j] = (short) i;
                   }
                   if (distMatrix[i][j] > im1jm1) {
                       distMatrix[i][j] = im1jm1;
                       from[i][j] = (short) (i-1); 
                   }
                   if (distMatrix[i][j] > ip1jm1) {
                       distMatrix[i][j] = ip1jm1;
                       from[i][j] = (short) (i+1);
                   }
               }

           }
       }
       int shortest = distMatrix[w-1][h-1];
       int shortestJ = w-1;
       for (int i = 0; i < w; i++) {
           if (distMatrix[i][h-1] < shortest) {
               shortest = distMatrix[i][h-1];
               shortestJ = i;
           }
       }
       
       int j = h-1;
       seam[h-1] = shortestJ;
       for (j = h-2; j > 0; j--) {
           seam[j] = from[seam[j+1]][j+1];
       }
       return seam;
   }
   
          
   public    void removeHorizontalSeam(int[] a) { // remove horizontal seam from current picture
       
       int w = width();
       int h = height();
       if (a.length > w) throw new java.lang.IllegalArgumentException();
       Picture tempPic = new Picture(width(), height()-1);
       
       for (int k = 0; k < w; k++) {
           for (int j = 0; j < a[k]; j++) {
               tempPic.set(k, j, picture.get(k, j));
           }
       }
       for (int k = 0; k < w; k++) {
           for (int j = h-1; j > a[k]; j--) {
               tempPic.set(k, j-1, picture.get(k, j));
           }
       }
       
       this.picture = tempPic;
       
   }   
   public    void removeVerticalSeam(int[] a) { // remove vertical   seam from current picture
       int w = width();
       int h = height();
       if (a.length > h) throw new java.lang.IllegalArgumentException();
       Picture tempPic = new Picture(width()-1, height());
       
       for (int k = 0; k < h; k++) {
           for (int i = 0; i < a[k]; i++) {
               tempPic.set(i, k, picture.get(i, k));
           }
       }
       for (int k = 0; k < h; k++) {
           for (int i = w-1; i > a[k]; i--) {
               tempPic.set(i-1, k, picture.get(i, k));
           }
       }
       
       this.picture = tempPic;
   }    
}

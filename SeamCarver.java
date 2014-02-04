package com.demshin.algorithms2;
import java.awt.Color;
import java.lang.Math;


public class SeamCarver {
   private Picture picture;
   private Pixel[][] pixels;
   public SeamCarver(Picture picture) {
       pixels = new Pixel[picture.width()][picture.height()];
       this.picture = picture;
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
       double rX = (colorXAfter.getRed()-colorXBefore.getRed())*(colorXAfter.getRed()-colorXBefore.getRed());
       double gX = (colorXAfter.getGreen()-colorXBefore.getGreen())*(colorXAfter.getGreen()-colorXBefore.getGreen());
       double bX = (colorXAfter.getBlue()-colorXBefore.getBlue())*(colorXAfter.getBlue()-colorXBefore.getBlue());
       double rY = (colorYAfter.getRed()-colorYBefore.getRed())*(colorYAfter.getRed()-colorYBefore.getRed());
       double gY = (colorYAfter.getGreen()-colorYBefore.getGreen())*(colorYAfter.getGreen()-colorYBefore.getGreen());
       double bY = (colorYAfter.getBlue()-colorYBefore.getBlue())*(colorYAfter.getBlue()-colorYBefore.getBlue());
       return rX+gX+bX+rY+gY+bY;
   }
   
   private  int energy1(int x, int y) { // energy of pixel at column x and row y in current picture
       if (x < 0 || y < 0 || x >= width() || y >= height()) throw new java.lang.IndexOutOfBoundsException();
       if (x == 0 || y == 0 || x == width()-1 || y == height()-1) return 195075;
       Color colorXBefore = picture.get(x-1, y);
       Color colorXAfter = picture.get(x+1, y);
       Color colorYBefore = picture.get(x, y-1);
       Color colorYAfter = picture.get(x, y+1);
       int rX = (colorXAfter.getRed()-colorXBefore.getRed())*(colorXAfter.getRed()-colorXBefore.getRed());
       int gX = (colorXAfter.getGreen()-colorXBefore.getGreen())*(colorXAfter.getGreen()-colorXBefore.getGreen());
       int bX = (colorXAfter.getBlue()-colorXBefore.getBlue())*(colorXAfter.getBlue()-colorXBefore.getBlue());
       int rY = (colorYAfter.getRed()-colorYBefore.getRed())*(colorYAfter.getRed()-colorYBefore.getRed());
       int gY = (colorYAfter.getGreen()-colorYBefore.getGreen())*(colorYAfter.getGreen()-colorYBefore.getGreen());
       int bY = (colorYAfter.getBlue()-colorYBefore.getBlue())*(colorYAfter.getBlue()-colorYBefore.getBlue());
       return rX+gX+bX+rY+gY+bY;
   }

   public   int[] findHorizontalSeam() {    // sequence of indices for horizontal seam in current picture
       fillPixelsH();
       int[] seam = new int[width()];
       int h = height();
       int w = width();
       for (int i = 1; i < w; i++) {
           for (int j = 0; j < h; j++) {
               if (j == 0) {
                   if (pixels[i][j].distance() > pixels[i-1][j].distance()+pixels[i-1][j].energyP()) {
                       pixels[i][j].updateDist(pixels[i-1][j].distance()+pixels[i-1][j].energyP());
                       pixels[i][j].updateFrom(pixels[i-1][j]);
                   }
                   if (pixels[i][j].distance() > pixels[i-1][j+1].distance()+pixels[i-1][j+1].energyP()) {
                       pixels[i][j].updateDist(pixels[i-1][j+1].distance()+pixels[i-1][j+1].energyP());
                       pixels[i][j].updateFrom(pixels[i-1][j+1]);
                   }
               }
               else if (j == h-1) {
                   if (pixels[i][j].distance() > pixels[i-1][j].distance()+pixels[i-1][j].energyP()) {
                       pixels[i][j].updateDist(pixels[i-1][j].distance()+pixels[i-1][j].energyP());
                       pixels[i][j].updateFrom(pixels[i-1][j]);
                   }
                   if (pixels[i][j].distance() > pixels[i-1][j-1].distance()+pixels[i-1][j-1].energyP()) {
                       pixels[i][j].updateDist(pixels[i-1][j-1].distance()+pixels[i-1][j-1].energyP());
                       pixels[i][j].updateFrom(pixels[i-1][j-1]);
                   }
               }
               else {
                   if (pixels[i][j].distance() > pixels[i-1][j].distance()+pixels[i-1][j].energyP()) {
                       pixels[i][j].updateDist(pixels[i-1][j].distance()+pixels[i-1][j].energyP());
                       pixels[i][j].updateFrom(pixels[i-1][j]);
                   }
                   if (pixels[i][j].distance() > pixels[i-1][j-1].distance()+pixels[i-1][j-1].energyP()) {
                       pixels[i][j].updateDist(pixels[i-1][j-1].distance()+pixels[i-1][j-1].energyP());
                       pixels[i][j].updateFrom(pixels[i-1][j-1]);
                   }
                   if (pixels[i][j].distance() > pixels[i-1][j+1].distance()+pixels[i-1][j+1].energyP()) {
                       pixels[i][j].updateDist(pixels[i-1][j+1].distance()+pixels[i-1][j+1].energyP());
                       pixels[i][j].updateFrom(pixels[i-1][j+1]);
                   }
               }
           }
       }
       Pixel shortest = pixels[w-1][h-1];
       for (int j = 0; j < h; j++) {
           if (pixels[w-1][j].distance() < shortest.distance()) shortest = pixels[w-1][j];
       }
       seam[w-1] = shortest.y();
       Pixel temp = shortest.from();
       for (int k = w-2; k >= 0; k--) {
           seam[k] = temp.y();
           temp = temp.from();
       }
       return seam;
   }    
   
   private class Pixel implements Comparable<Pixel> { 
       private short x, y;
       private int dist;
       private Pixel from;
       private int energy;

       public Pixel(short x, short y, Pixel from, int dist) {
           this.from = from;
           this.x = x;
           this.y = y;
           this.dist = dist;
           this.energy = energy1(x, y);
       }
       
       public Pixel(short x, short y, int dist) {
           this.x = x;
           this.y = y;
           this.dist = dist;
           this.energy = energy1(x, y);
       }
       
       public Pixel(short x, short y) {
           this.x = x;
           this.y = y;
           this.energy = energy1(x, y);
           this.dist = Integer.MAX_VALUE;
       }
       public int distance() {
           return dist;
       }
       public void updateDist(int dist) {
           this.dist = dist;
       }
       public void updateFrom(Pixel from) {
           this.from = from;
       }
       public int energyP() {
           return energy;
       }
       public short x() {
           return x;
       }
       public short y() {
           return y;
       }
       public Pixel from() {
           return from;
       }
    @Override
    public int compareTo(Pixel o2) {
        if (distance() < o2.distance()) return -1;
        else if (distance() > o2.distance()) return 1;
        return 0;
    }
   }
   
   private void fillPixelsV() {
       int h = height();
       int w = width();
       for (short i = 0; i < w; i++) {
           pixels[i][0] = new Pixel(i, (short) 0, 0);
       }
       for (short i = 0; i < w; i++) {
           for (short j = 1; j < h; j++) {
               pixels[i][j] = new Pixel(i, j, Integer.MAX_VALUE);
           }
       }
   }
   
   private void fillPixelsH() {
       int h = height();
       int w = width();
       for (short j = 0; j < h; j++) {
           pixels[0][j] = new Pixel((short) 0, j, 0);
       }
       for (short j = 0; j < h; j++) {
           for (short i = 1; i < w; i++) {
               pixels[i][j] = new Pixel(i, j, Integer.MAX_VALUE);
           }
       }
   }
   
   public   int[] findVerticalSeam() {
       fillPixelsV();
       int[] seam = new int[height()];
       int h = height();
       int w = width();
       for (int j = 1; j < h; j++) {
           for (int i = 0; i < w; i++) {
               if (i == 0) {
                   if (pixels[i][j].distance() > pixels[i][j-1].distance()+pixels[i][j-1].energyP()) {
                       pixels[i][j].updateDist(pixels[i][j-1].distance()+pixels[i][j-1].energyP());             
                       pixels[i][j].updateFrom(pixels[i][j-1]); 
                   }
                   if (pixels[i][j].distance() > pixels[i+1][j-1].distance()+pixels[i+1][j-1].energyP()) {
                       pixels[i][j].updateDist(pixels[i+1][j-1].distance()+pixels[i+1][j-1].energyP());
                       pixels[i][j].updateFrom(pixels[i+1][j-1]);
                   }
               }
               else if (i == w-1) {
                   if (pixels[i][j].distance() > pixels[i][j-1].distance()+pixels[i][j-1].energyP()) {
                       pixels[i][j].updateDist(pixels[i][j-1].distance()+pixels[i][j-1].energyP());
                       pixels[i][j].updateFrom(pixels[i][j-1]);
                   }
                   if (pixels[i][j].distance() > pixels[i-1][j-1].distance()+pixels[i-1][j-1].energyP()) {
                       pixels[i][j].updateDist(pixels[i-1][j-1].distance()+pixels[i-1][j-1].energyP());
                       pixels[i][j].updateFrom(pixels[i-1][j-1]);
                   }
               }
               else {
                   if (pixels[i][j].distance() > pixels[i][j-1].distance()+pixels[i][j-1].energyP()) {
                       pixels[i][j].updateDist(pixels[i][j-1].distance()+pixels[i][j-1].energyP());
                       pixels[i][j].updateFrom(pixels[i][j-1]);
                   }
                   if (pixels[i][j].distance() > pixels[i-1][j-1].distance()+pixels[i-1][j-1].energyP()) {
                       pixels[i][j].updateDist(pixels[i-1][j-1].distance()+pixels[i-1][j-1].energyP());
                       pixels[i][j].updateFrom(pixels[i-1][j-1]);
                   }
                   if (pixels[i][j].distance() > pixels[i+1][j-1].distance()+pixels[i+1][j-1].energyP()) {
                       pixels[i][j].updateDist(pixels[i+1][j-1].distance()+pixels[i+1][j-1].energyP());
                       pixels[i][j].updateFrom(pixels[i+1][j-1]);
                   }
               }
           }
       }
       Pixel shortest = pixels[w-1][h-1];
       for (int i = 0; i < w; i++) {
           if (pixels[i][h-1].distance() < shortest.distance()) shortest = pixels[i][h-1];
       }
       seam[h-1] = shortest.x();
       Pixel temp = shortest.from();
       for (int k = h-2; k >= 0; k--) {
           seam[k] = temp.x();
           temp = temp.from();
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

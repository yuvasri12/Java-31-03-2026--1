import  java.util.Scanner;
public class Arr {
    public static void main(String[] args) {
        String[] Playlist = {"Song1","Song2","Song3"};
        System.out.print(Playlist[0]);
        int []  score = new  int [5];
        Scanner scann = new Scanner (System.in);
        score[0] = scann.nextInt();
        score[1] = scann.nextInt();
        score[2] = scann.nextInt();
        score[3] = scann.nextInt();
        score[4] = scann.nextInt();
        System.out.println (score[0]+score[1]+score[2]+score[3]+score[4]);
    }
}

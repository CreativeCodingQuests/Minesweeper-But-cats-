import javax.imageio.ImageIO;
import javax.swing.*;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.HashSet;
import java.util.Random;
import static javax.swing.SwingUtilities.paintComponent;


/**
 Nothing = 0|
 Mine = -1|
 1, 2, 3, ect. = Surrounding minds|
 */
public class GamePanel {
    boolean Spawn = true;
    int[][] matrix = new int[9][9]; // A 3x4 matrix (3 rows, 4 columns)
    HashSet<String> Locations = new HashSet<String>();
    HashSet<String> flags = new HashSet <>();
    JPanel Panel;
    HashSet<String> SurroundingZeros = new HashSet <>();
    File imageFile = new File("src/AnotherPlunger_flag.PNG");
    BufferedImage bufferedImage = ImageIO.read(imageFile);

    File CatFile = new File("src/FunnyCats.PNG");
    BufferedImage catImage = ImageIO.read(CatFile);

    public GamePanel() throws IOException {
        JFrame Window = new JFrame();
        Window.setBounds(600,600,500,500);
        Window.setVisible(true);
        Panel = new JPanel(){
            @Override
            protected void paintComponent(Graphics g){
                super.paintComponent(g);
                g.drawImage(catImage, 0,0,500,500, null);
                for (int i = 0; i < 10; i++) {
                    g.drawLine(i * 50, 500, i * 50, 1);
                    g.drawLine(500,i*50,1,i*50);
                    DrawClickedNumbers(g);
                }
                DrawFlag(g);

            }
        };
        Window.add(Panel);
        Window.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
                SurroundingZeros.clear();
                if (SwingUtilities.isRightMouseButton(e)) {
                    System.out.println("Right click pressed!");
                    if(!flags.contains(((e.getX()-9)/50)+" "+((e.getY()-32)/50)))
                    flags.add((((e.getX()-9)/50)+" "+((e.getY()-32)/50)));
                    else
                        flags.remove((((e.getX()-9)/50)+" "+((e.getY()-32)/50)));
                    System.out.println(flags);
                } else {
                System.out.println(((e.getX()-9)/50)+" "+((e.getY()-32)/50));
               if(Spawn){
                   spawnMines((e.getX()-9)/50, (e.getY()-32)/50);
                 signNumbers();
               }
                Spawn = false;
              checkNeighbors((e.getX()-9)/50, ((e.getY()-32)/50));
                printGrid();
               if(!flags.contains((e.getX()-9)/50 + " " + (e.getY()-32)/50)) Locations.add((e.getX()-9)/50 + " " + (e.getY()-32)/50);
                System.out.println("These are the items and locations");
                System.out.println(Locations);
                System.out.println("This is the end of locations");
                if(Locations.size() == 71){
                    System.out.println("Darnit, you win...");
                }}
                if(matrix[(e.getX()-9)/50][(e.getY()-32)/50] == 0){
                    System.out.println("You have clicked on a zero!");
                    SurroundingZeros.add(((e.getX()-9)/50 + " " + (e.getY()-32)/50));
                    CheckSurroundingZeros((e.getX()-9)/50,(e.getY()-32)/50);
                    printSurroundingZeros();
                }
                Panel.repaint();
            }

            @Override
            public void mousePressed(MouseEvent e) {

            }

            @Override
            public void mouseReleased(MouseEvent e) {

            }

            @Override
            public void mouseEntered(MouseEvent e) {

            }

            @Override
            public void mouseExited(MouseEvent e) {

            }
        });
    }
    public void printGrid(){
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                System.out.print(matrix[j][i] + " ");
            }
            System.out.println();
        }

    }
    public void spawnMines(int startX, int startY){
        Random r = new Random();
        System.out.println(r.nextInt(9));
        for (int i = 0; i < 10; i++) {
            int x = r.nextInt(9);
            int y = r.nextInt(9);
            if (matrix[x][y] == -1 || (x == startX && y == startY)){
                i--;
                continue;
            }
            matrix[x][y] = -1;
        }
    }
    public int checkNeighbors(int x, int y){
        int surroundingMines = 0;
        if (x>0 && matrix[x-1][y] == -1) surroundingMines++;
        if (x>0 && y>0 && matrix[x-1][y-1] == -1) surroundingMines++;
        if (y>0 && matrix[x][y-1] == -1) surroundingMines++;
        if (x<8 && y<8 && matrix[x+1][y+1] == -1) surroundingMines++;
        if (x>0 && y<8 && matrix[x-1][y+1] == -1) surroundingMines++;
        if (x<8 && y>0 && matrix[x+1][y-1] == -1) surroundingMines++;
        if (x<8 && matrix[x+1][y] == -1) surroundingMines++;
        if (y<8 && matrix[x][y+1] == -1) surroundingMines++;
        System.out.println("surroundingMines:" + surroundingMines );
        return surroundingMines;
    }
    public void signNumbers(){
        for(int i=0; i<matrix.length; i++) {
            for(int j=0; j<matrix.length; j++){
               if(matrix[j][i] != -1)matrix[j][i] = checkNeighbors(j, i);
            }
        }
    }
    public void drawNumbers(Graphics f){
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j <9; j++) {
                f.drawString(String.valueOf(matrix[i][j]), i*50+15, j*50+35);
            }
        }
    }
    public void DrawClickedNumbers(Graphics f){
        f.setFont(new Font("Arial", Font.BOLD, 32));
 /*     for (int i = 0; i < Locations.size(); i++) {
            int ii = Integer.parseInt(Locations.get(i).split(" ")[0]);
            int jj = Integer.parseInt(Locations.get(i).split(" ")[1]);
            System.out.println(ii+" : "+jj);
            if(matrix[ii][jj] == -1){
                System.out.println("HAHA, YOU LOST NEWBIE!!!");
                System.exit(0);}
            f.drawString(String.valueOf(matrix[ii][jj]),ii*50+15, jj*50+35); */

    //    }
        for(String s:Locations){
            int ii = Integer.parseInt(s.split(" ")[0]);
            int jj = Integer.parseInt(s.split(" ")[1]);
            if(matrix[ii][jj] == -1){
                System.out.println("HAHA, YOU LOST NEWBIE!!!");
                System.exit(0);}
            f.drawString(String.valueOf(matrix[ii][jj]),ii*50+15, jj*50+35);
        }
    }
    public void DrawFlag(Graphics g){
        for(String s:flags){
            int ii = Integer.parseInt(s.split(" ")[0]);
            int jj = Integer.parseInt(s.split(" ")[1]);
            g.drawImage(bufferedImage, ii*50, jj*50, 50, 50,null);
        }
    }
    public void CheckSpaces (){

    }
    public void printSurroundingZeros(){
        for(String s : SurroundingZeros){
            System.out.println(s);
        }
    }
    public void CheckSurroundingZeros (int x, int y){
        if(IsInSurroundingZerosAlready(x,y)){
            return;
        }
        System.out.println("We are printing Surrounding zeros" + SurroundingZeros);
        Locations.addAll(SurroundingZeros);

        SurroundingZeros.add(x+" "+y);
        if(x > 0 && x < 8 && y > 0 && y < 8 && matrix[x-1][y] == 0){
            System.out.println("Left is a zero");
           // SurroundingZeros.add(x-1+" "+y);
            CheckSurroundingZeros(x-1, y);
        }
        if(x > 0 && x < 8 && y > 0 && y < 8 && matrix[x+1][y] == 0){
            System.out.println("Right is a zero");
          //  SurroundingZeros.add(x+1+" "+y);
            CheckSurroundingZeros(x+1, y);
        }
        if(x > 0 && x < 8 && y > 0 && y < 8 && matrix[x][y-1] == 0){
            System.out.println("Up is a zero");
           // SurroundingZeros.add(x+" "+(y-1));
            CheckSurroundingZeros(x, y-1);
        }
        if(x > 0 && x < 8 && y > 0 && y < 8 && matrix[x][y+1] == 0){
            System.out.println("Down is a zero");
          //  SurroundingZeros.add(x+" "+(y+1));
           CheckSurroundingZeros(x, y+1);
        }
    }
    public boolean  IsInSurroundingZerosAlready(int x, int y){
        for (String s:SurroundingZeros) {
            String[] sr = s.split(" ");
            if(x == Integer.parseInt(sr[0]) && y == Integer.parseInt(sr[1])){
                return true;
            }
        }
        return false;
    }
}

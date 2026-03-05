import greenfoot.*;

public class My_Worlds extends World
{
    private int timer = 0; // Timer für Ghost-Spawn

    public My_Worlds()
    {       
        super(1000, 800, 1); 
        
        addObject(new Player(), 488, 669);  
        addObject(new Goast(), 425, 300);   
        addObject(new Goast(), 500, 300); 
        addObject(new Goast(), 575, 300); 
        addObject(new Coins(),910 , 700);
        addObject(new Coins(),910 , 600);
        addObject(new Coins(),910 , 500);
        addObject(new Coins(),910 , 400);
        addObject(new Coins(),910 , 300);
        addObject(new Coins(),910 , 200);
        addObject(new Coins(),910 , 100);
        addObject(new Coins(),110 , 700);
        addObject(new Coins(),110 , 600);
        addObject(new Coins(),110 , 500);
        addObject(new Coins(),110 , 400);
        addObject(new Coins(),110 , 300);
        addObject(new Coins(),110 , 200);
        addObject(new Coins(),110 , 100);
        //mitte
        addObject(new Coins(),567 , 400);
        addObject(new Coins(),497, 400);
        addObject(new Coins(),431 , 400);
        addObject(new Coins(),240 , 400);
        addObject(new Coins(),240, 500);
        addObject(new Coins(),240 , 600);
        addObject(new Coins(),746 , 400);
        addObject(new Coins(),746 , 500);
        addObject(new Coins(),746 , 600);
        addObject(new Coins(),830 , 67);
        addObject(new Coins(),730 , 67);
        addObject(new Coins(),630 , 67);
        addObject(new Coins(),530 , 67);
        addObject(new Coins(),430 , 67);
        addObject(new Coins(),330 , 67);
        addObject(new Coins(),230 , 67);
        addObject(new Coins(),187 , 737);
        addObject(new Coins(),287 , 737);
        addObject(new Coins(),387 , 737);
        addObject(new Coins(),570 , 737);
        addObject(new Coins(),670 , 737);
        addObject(new Coins(),770 , 737);
        addObject(new Coins(),431 , 495);
        addObject(new Coins(),551 , 495);
        addObject(new Coins(),240 , 170);
        addObject(new Coins(),240 , 270);
        addObject(new Coins(),746 , 170);
        addObject(new Coins(),746 , 270);
        addObject(new Coins(),340 , 222);
        addObject(new Coins(),440 , 222);
        addObject(new Coins(),540 , 222);
        addObject(new Coins(),640 , 222);

        // Normale Wände
        int[][] koords = {
            {45, 64}, {45, 138}, {45, 210}, {45, 290}, {45, 370}, {45, 450}, {45, 530}, {45, 600}, {45, 670}, {45, 740},
            {20, 64}, {20, 138}, {20, 210}, {20, 290}, {20, 370}, {20, 450}, {20, 530}, {20, 600}, {20, 670}, {20, 740},
            {989, 64}, {989, 138}, {989, 210}, {989, 290}, {989, 370}, {989, 450}, {989, 530}, {989, 600}, {989, 670}, {989, 740},
            {189, 271}, {395, 400}, {613, 400}, {490,213}, {188, 345}, {191, 530}, {490,586}, {811, 279}, {811, 351}, {812, 560},
            {340, 670}, {649, 670}, {690 , 176}, {288, 175}, {488, 137}, {491, 745},
        };
        
        for (int i = 0; i < koords.length; i++) {
            addObject(new Walls_Gerade(), koords[i][0], koords[i][1]);
        }
        
        // Horizontale (gedrehte) Wände
        int[][] koords2 = {
            {84, 783}, {158, 783}, {230, 783}, {300, 783}, {380, 783}, {460, 783}, {540, 783}, {620, 783}, {700, 783}, {780, 783},
            {860, 783}, {940, 783}, {84, 18}, {158, 18}, {230, 18}, {300, 18}, {380, 18}, {460, 18}, {540, 18}, {620, 18},
            {700, 18}, {780, 18}, {860, 18}, {940, 18}, {500, 442}, {430, 442}, {570, 442}, {445, 173}, {522, 173}, {230, 309},
            {448, 545}, {523,545}, {760,315}, {292, 642}, {690, 642}, {246, 129}, {730, 129}, {965, 16}, {970, 787}, {11, 19}, {11, 786},
        };
        
        for (int i2 = 0; i2 < koords2.length; i2++) {
            Walls_Gerade wall = new Walls_Gerade();
            wall.setRotation(90);
            addObject(wall, koords2[i2][0], koords2[i2][1]);
        }
    }

    public void act() {
        timer++;
        if(timer >= 600) { // 10 Sekunden
            addObject(new Goast(), 500, 300);
            timer = 0; // Reset, falls wiederholt spawnen soll
        }
    }

   
}
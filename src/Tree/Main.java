package Tree;

import java.awt.*;

public class Main {
    public static void main(String[] args) {
        Tree myFavoriteOakTree = new Tree(120, 12, TreeType.OAK);

        myFavoriteOakTree.announceTallTree();

        Tree myFavoriteMapleTree = new Tree(90, 30, TreeType.MAPLE);

        myFavoriteMapleTree.announceTallTree();

        Color myTrunkColor = Tree.TRUNK_COLOR;

        Color myDefaultWhite = Color.WHITE;

        Color myDefaultBlue = Color.BLUE;

        Color brighterBlue = myDefaultBlue.brighter();



        System.out.println(Tree.TRUNK_COLOR);


        Tree.announceTree();

        System.out.println(myFavoriteMapleTree.getTreeType());
        System.out.println(myFavoriteMapleTree.getHeightFt());
        System.out.println(myFavoriteMapleTree.getTrunkDiameterInches());

        myFavoriteMapleTree.announceTallTree();

        myFavoriteMapleTree.grow();
    }
}

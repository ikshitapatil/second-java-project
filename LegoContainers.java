public class LegoContainers {

    public static void main(String[] args) {

        int amountOfBricksPatil = 73;
        int containerCapacityPatil = 8;

        int fullContainersPatil = amountOfBricksPatil / containerCapacityPatil;

        int remainingBlocksPatil = amountOfBricksPatil % containerCapacityPatil;

        int totalContainersPatil;

        if (remainingBlocksPatil > 0) {
            totalContainersPatil = fullContainersPatil + 1;
        } else {
            totalContainersPatil = fullContainersPatil;
        }

        System.out.println("Total bricks: " + amountOfBricksPatil);
        System.out.println("Container capacity: " + containerCapacityPatil);
        System.out.println("Full containers: " + fullContainersPatil);
        System.out.println("Total containers needed: " + totalContainersPatil);
        System.out.println("Blocks in partially filled container: " + remainingBlocksPatil);

    }
}
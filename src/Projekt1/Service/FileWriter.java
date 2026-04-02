package Projekt1.Service;

import Projekt1.Composition.TrainComposition;

import java.io.*;
import java.nio.file.Files;
import java.util.Comparator;
import java.util.Vector;

public class FileWriter implements Runnable {
    Vector<TrainComposition> trains;
    private boolean canWriteToFile = true;

    public FileWriter(Vector<TrainComposition> trains) {
        this.trains = trains;
    }


    public void writeToFile() {
        String filePath = "AppState.txt";
        File file = new File(filePath);
        try {
            Files.deleteIfExists(file.toPath());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        try {
            while (canWriteToFile) {
                String textToWrite;
                if (!trains.isEmpty()) {
                    for (TrainComposition train : trains) {
                        train.sortCarriages();
                    }
                    trains.sort(new Comparator<TrainComposition>() {
                        @Override
                        public int compare(TrainComposition o1, TrainComposition o2) {
                            return o2.getRemainingDistance() - o1.getRemainingDistance();
                        }
                    });
                    textToWrite = trains.toString();
                } else {
                    textToWrite = "No trains available";
                }
                FileOutputStream fileStream = new FileOutputStream(file, true);
                PrintWriter printWriter = new PrintWriter(fileStream);
                printWriter.println(textToWrite);
                printWriter.close();
                refreshFileWrite(5000);
            }
        } catch (FileNotFoundException e) {
            System.out.println("File AppState.txt not found");
        }
    }

    public boolean isCanWriteToFile() {
        return canWriteToFile;
    }

    public void setCanWriteToFile(boolean canWriteToFile) {
        this.canWriteToFile = canWriteToFile;
    }

    public void refreshFileWrite(long waitTime) {
        try {
            Thread.sleep(waitTime);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void run() {
        writeToFile();
    }
}

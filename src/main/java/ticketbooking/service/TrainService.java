package ticketbooking.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import ticketbooking.entities.Train;
import ticketbooking.entities.User;

import javax.imageio.IIOException;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class TrainService {
    Train train;
    List<Train> trainList;

    private ObjectMapper objectMapper =  new ObjectMapper();
    private static final String TRAINS_PATH= "src/main/java/ticketbooking/localdb/trains.json";

    public TrainService() throws IOException {
        loadTrains();
    }

    public TrainService(Train train) throws IOException{
        this.train = train;
        loadTrains();
    }

    private List<Train> loadTrains() throws IOException {
        File trains = new File(TRAINS_PATH);
        trainList = objectMapper.readValue(trains, new TypeReference<List<Train>>() {
        });
        return trainList;
    }

    public List<Train> getTrains(String source, String destination) {
        return trainList.stream().filter(train1 -> isValid(train1, source, destination)).collect(Collectors.toList());
    }

    private boolean isValid(Train train, String source, String destination) {
        List<String> stations = train.getStations();
        int sourceIndex = stations.indexOf(source);
        int desIndex =  stations.indexOf(destination);
        return sourceIndex!= -1 && desIndex!= -1 && sourceIndex < desIndex;
    }


    public void addTrains(Train newTrain) {
        // Check if a train with the same trainId already exists
        Optional<Train> existingTrain = trainList.stream()
                .filter(train -> train.getTrainId().equalsIgnoreCase(newTrain.getTrainId()))
                .findFirst();
        if (existingTrain.isPresent()) {
            // If a train with the same trainId exists, update it instead of adding a new one
            updateTrain(newTrain);
        } else {
            // Otherwise, add the new train to the list
            trainList.add(newTrain);
            saveTrainListToFile();
        }
    }

    private void updateTrain(Train updateTrain) {
        // Find the index of the train with the same trainId
        OptionalInt index = IntStream.range(0, trainList.size())
                            .filter(i -> trainList.get(i).getTrainId().equals(updateTrain.getTrainId())).findFirst();
        if(index.isPresent()){
            // If found, replace the existing train with the updated one
            trainList.set(index.getAsInt(), updateTrain);
            saveTrainListToFile();
        }else {
            // If not found, treat it as adding a new train
            addTrains(updateTrain);
        }

    }

    private void saveTrainListToFile() {
        try {
            objectMapper.writeValue(new File(TRAINS_PATH), trainList);
        } catch (IOException e) {
            e.printStackTrace(); // Handle the exception based on your application's requirements
        }
    }
}

package persistence;

import org.json.JSONObject;

// Referenced from: https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo
// Represents an Interface for an object that can be written to file as JSON data
public interface Writable {
    // EFFECTS: returns this as a JSON object
    JSONObject toJson();
}

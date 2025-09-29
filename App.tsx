import { StyleSheet, Text, View, NativeModules, Button } from "react-native";

const { ActivitySwitcher } = NativeModules;

export default function App() {
  const switchToNative = () => {
    try {
      ActivitySwitcher.switchToNativeActivity();
    } catch (error) {
      console.error("Error switching to native:", error);
    }
  };

  return (
    <View style={styles.container}>
      <Text style={styles.title}>React Native App</Text>

      <Button title="Switch to Native Activity" onPress={switchToNative} />
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: "#fff",
    alignItems: "center",
    justifyContent: "center",
    padding: 20,
  },
  title: {
    fontSize: 24,
    marginBottom: 10,
  },
});

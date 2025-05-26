import imgui.extension.imndslider.ImNDSlider;
import imgui.flag.ImGuiCond;
import imgui.internal.ImGui;
import imgui.type.ImBoolean;

import java.awt.*;
import java.net.URI;
import java.nio.ByteBuffer;

public class ExampleNDSlider {

    public static float[] value2 = new float[]{0.5f, 0.5f};
    public static float[] value3 = new float[]{0.5f, 0.5f, 0.5f};

    public static void show(ImBoolean showImNDSlider) {
        ImGui.setNextWindowSize(400, 200, ImGuiCond.Once);
        ImGui.setNextWindowPos(ImGui.getMainViewport().getPosX() + 100, ImGui.getMainViewport().getPosY() + 100, ImGuiCond.Once);
        if (ImGui.begin("ImNDSlider Demo", showImNDSlider)) {
            ImGui.text("This a demo for ImGui NDSlider");
            
            if (ImGui.beginTable("MyTable", 2)) {
                ImGui.tableNextRow();
                
                ImGui.tableSetColumnIndex(0);
                ImNDSlider.inputVec2("Input Vec2", value2, new float[]{0.0f, 0.0f}, new float[]{1.0f, 1.0f}, 1.0f);

                ImGui.tableSetColumnIndex(1);
                ImNDSlider.inputVec2("Input Vec2", value2, new float[]{0.0f, 0.0f}, new float[]{1.0f, 1.0f}, 1.0f);

                ImGui.endTable();
            }
            ImNDSlider.inputVec2("Input Vec2", value2, new float[]{0.0f, 0.0f}, new float[]{1.0f, 1.0f}, 0.8f);
            ImNDSlider.inputVec3("Input Vec3", value3, new float[]{0.0f, 0.0f, 0.0f}, new float[]{1.0f, 1.0f, 1.0f}, 0.8f);
        }
        ImGui.end();
    }
}

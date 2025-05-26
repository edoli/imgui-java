package imgui.extension.imndslider;

import imgui.ImDrawList;
import imgui.ImVec2;
import imgui.ImVec4;
import imgui.binding.annotation.ArgValue;
import imgui.binding.annotation.ArgVariant;
import imgui.binding.annotation.BindingMethod;
import imgui.binding.annotation.BindingSource;
import imgui.binding.annotation.OptArg;
import imgui.binding.annotation.ReturnValue;
import imgui.internal.ImGuiContext;
import imgui.type.ImBoolean;
import imgui.type.ImDouble;
import imgui.type.ImFloat;

@BindingSource
public final class ImNDSlider {
    private ImNDSlider() {
    }

    /*JNI
        #include "_imndslider.h"
     */

    /**
     * Input for a 2D vector with a slider. Returns true if the value was modified.
     */
    @BindingMethod
    public static native boolean InputVec2(String label, 
                                          float[] value, 
                                          float[] minValue,
                                          float[] maxValue,
                                          float zoom);

    /**
     * Input for a 3D vector with a slider. Returns true if the value was modified.
     */
    @BindingMethod
    public static native boolean InputVec3(String label, 
                                          float[] value,
                                          float[] minValue,
                                          float[] maxValue,
                                          float zoom);

    /**
     * Slider for 2D scalar values. Returns true if the value was modified.
     */
    @BindingMethod
    public static native boolean SliderScalar2D(String label,
                                               ImFloat valueX,
                                               ImFloat valueY,
                                               float minX,
                                               float maxX,
                                               float minY,
                                               float maxY,
                                               float zoom);

    /**
     * Slider for 3D scalar values. Returns true if the value was modified.
     */
    @BindingMethod
    public static native boolean SliderScalar3D(String label,
                                               ImFloat valueX,
                                               ImFloat valueY,
                                               ImFloat valueZ,
                                               float minX,
                                               float maxX,
                                               float minY,
                                               float maxY,
                                               float minZ,
                                               float maxZ,
                                               float zoom);
}
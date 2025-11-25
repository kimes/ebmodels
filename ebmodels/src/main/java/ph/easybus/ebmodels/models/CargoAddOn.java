package ph.easybus.ebmodels.models;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;
import androidx.databinding.BaseObservable;
import androidx.databinding.Bindable;

import org.json.JSONException;
import org.json.JSONObject;

import ph.easybus.ebmodels.BR;

public class CargoAddOn extends BaseObservable implements Parcelable {

    public static final int SIZE_SMALL = 0, SIZE_MEDIUM = 1, SIZE_LARGE = 2, SIZE_XLARGE = 3;

    public static final int TYPE_BOX = 0, TYPE_PLASTIC = 1;

    @Bindable
    private int count = 0, type = TYPE_BOX, size = SIZE_SMALL;

    @Bindable
    private double amount = 0d;

    public CargoAddOn(int type, int size) {
        this.type = type;
        this.size = size;
    }

    public CargoAddOn(Parcel parcel) {
        int[] ints = new int[3];
        parcel.readIntArray(ints);
        count = ints[0];
        type = ints[1];
        size = ints[2];

        double[] doubles = new double[1];
        parcel.readDoubleArray(doubles);
        amount = doubles[0];
    }

    public CargoAddOn(JSONObject object) {
        try {
            count = object.getInt("count");
            type = object.getInt("type");
            size = object.getInt("size");
            amount = object.getDouble("amount");
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override
    public int describeContents() { return 0; }

    @Override
    public void writeToParcel(@NonNull Parcel parcel, int flags) {
        parcel.writeIntArray(new int[] { count, type, size });
        parcel.writeDoubleArray(new double[] { amount });
    }

    public JSONObject toJSON() {
        JSONObject object = new JSONObject();

        try {
            object.put("count", count);
            object.put("type", type);
            object.put("size", size);
            object.put("amount", amount);
        } catch (JSONException e) {
            e.printStackTrace();
        }

        return object;
    }

    public int getCount() { return count; }

    public int getType() { return type; }

    public int getSize() { return size; }

    public double getAmount() { return amount; }

    public void setCount(int count) {
        this.count = count;
        notifyPropertyChanged(BR.count);
    }

    public void setType(int type) {
        this.type = type;
        notifyPropertyChanged(BR.type);
    }

    public void setSize(int size) {
        this.size = size;
        notifyPropertyChanged(BR.size);
    }

    public void setAmount(double amount) {
        this.amount = amount;
        notifyPropertyChanged(BR.amount);
    }

    public static Parcelable.Creator<CargoAddOn> CREATOR = new Parcelable.Creator<CargoAddOn>() {
        @Override
        public CargoAddOn createFromParcel(Parcel source) {
            return null;
        }

        @Override
        public CargoAddOn[] newArray(int size) {
            return new CargoAddOn[size];
        }
    };
}

package com.diana.resepapp.data.remote.model;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\bW\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0099\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u001fJ\t\u0010=\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010H\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u00d5\u0002\u0010Y\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010Z\u001a\u00020[2\b\u0010\\\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\u0018\u0010]\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030_0^J\t\u0010`\u001a\u00020aH\u00d6\u0001J\t\u0010b\u001a\u00020\u0003H\u00d6\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010!R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010!R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010!R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\'\u0010!R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010!R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010!R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010!R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010!R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010!R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010!R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010!R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u0010!R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u0010!R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u0010!R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b2\u0010!R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u0010!R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b4\u0010!R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b5\u0010!R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b6\u0010!R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b7\u0010!R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b8\u0010!R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b9\u0010!R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b:\u0010!R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b;\u0010!R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b<\u0010!\u00a8\u0006c"}, d2 = {"Lcom/diana/resepapp/data/remote/model/Meal;", "", "idMeal", "", "strMeal", "strCategory", "strArea", "strInstructions", "strMealThumb", "strTags", "strYoutube", "strIngredient1", "strIngredient2", "strIngredient3", "strIngredient4", "strIngredient5", "strIngredient6", "strIngredient7", "strIngredient8", "strIngredient9", "strIngredient10", "strMeasure1", "strMeasure2", "strMeasure3", "strMeasure4", "strMeasure5", "strMeasure6", "strMeasure7", "strMeasure8", "strMeasure9", "strMeasure10", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getIdMeal", "()Ljava/lang/String;", "getStrArea", "getStrCategory", "getStrIngredient1", "getStrIngredient10", "getStrIngredient2", "getStrIngredient3", "getStrIngredient4", "getStrIngredient5", "getStrIngredient6", "getStrIngredient7", "getStrIngredient8", "getStrIngredient9", "getStrInstructions", "getStrMeal", "getStrMealThumb", "getStrMeasure1", "getStrMeasure10", "getStrMeasure2", "getStrMeasure3", "getStrMeasure4", "getStrMeasure5", "getStrMeasure6", "getStrMeasure7", "getStrMeasure8", "getStrMeasure9", "getStrTags", "getStrYoutube", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "getIngredientList", "", "Lkotlin/Pair;", "hashCode", "", "toString", "app_debug"})
public final class Meal {
    @com.google.gson.annotations.SerializedName(value = "idMeal")
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String idMeal = null;
    @com.google.gson.annotations.SerializedName(value = "strMeal")
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String strMeal = null;
    @com.google.gson.annotations.SerializedName(value = "strCategory")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String strCategory = null;
    @com.google.gson.annotations.SerializedName(value = "strArea")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String strArea = null;
    @com.google.gson.annotations.SerializedName(value = "strInstructions")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String strInstructions = null;
    @com.google.gson.annotations.SerializedName(value = "strMealThumb")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String strMealThumb = null;
    @com.google.gson.annotations.SerializedName(value = "strTags")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String strTags = null;
    @com.google.gson.annotations.SerializedName(value = "strYoutube")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String strYoutube = null;
    @com.google.gson.annotations.SerializedName(value = "strIngredient1")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String strIngredient1 = null;
    @com.google.gson.annotations.SerializedName(value = "strIngredient2")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String strIngredient2 = null;
    @com.google.gson.annotations.SerializedName(value = "strIngredient3")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String strIngredient3 = null;
    @com.google.gson.annotations.SerializedName(value = "strIngredient4")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String strIngredient4 = null;
    @com.google.gson.annotations.SerializedName(value = "strIngredient5")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String strIngredient5 = null;
    @com.google.gson.annotations.SerializedName(value = "strIngredient6")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String strIngredient6 = null;
    @com.google.gson.annotations.SerializedName(value = "strIngredient7")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String strIngredient7 = null;
    @com.google.gson.annotations.SerializedName(value = "strIngredient8")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String strIngredient8 = null;
    @com.google.gson.annotations.SerializedName(value = "strIngredient9")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String strIngredient9 = null;
    @com.google.gson.annotations.SerializedName(value = "strIngredient10")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String strIngredient10 = null;
    @com.google.gson.annotations.SerializedName(value = "strMeasure1")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String strMeasure1 = null;
    @com.google.gson.annotations.SerializedName(value = "strMeasure2")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String strMeasure2 = null;
    @com.google.gson.annotations.SerializedName(value = "strMeasure3")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String strMeasure3 = null;
    @com.google.gson.annotations.SerializedName(value = "strMeasure4")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String strMeasure4 = null;
    @com.google.gson.annotations.SerializedName(value = "strMeasure5")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String strMeasure5 = null;
    @com.google.gson.annotations.SerializedName(value = "strMeasure6")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String strMeasure6 = null;
    @com.google.gson.annotations.SerializedName(value = "strMeasure7")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String strMeasure7 = null;
    @com.google.gson.annotations.SerializedName(value = "strMeasure8")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String strMeasure8 = null;
    @com.google.gson.annotations.SerializedName(value = "strMeasure9")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String strMeasure9 = null;
    @com.google.gson.annotations.SerializedName(value = "strMeasure10")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String strMeasure10 = null;
    
    public Meal(@org.jetbrains.annotations.NotNull()
    java.lang.String idMeal, @org.jetbrains.annotations.NotNull()
    java.lang.String strMeal, @org.jetbrains.annotations.Nullable()
    java.lang.String strCategory, @org.jetbrains.annotations.Nullable()
    java.lang.String strArea, @org.jetbrains.annotations.Nullable()
    java.lang.String strInstructions, @org.jetbrains.annotations.Nullable()
    java.lang.String strMealThumb, @org.jetbrains.annotations.Nullable()
    java.lang.String strTags, @org.jetbrains.annotations.Nullable()
    java.lang.String strYoutube, @org.jetbrains.annotations.Nullable()
    java.lang.String strIngredient1, @org.jetbrains.annotations.Nullable()
    java.lang.String strIngredient2, @org.jetbrains.annotations.Nullable()
    java.lang.String strIngredient3, @org.jetbrains.annotations.Nullable()
    java.lang.String strIngredient4, @org.jetbrains.annotations.Nullable()
    java.lang.String strIngredient5, @org.jetbrains.annotations.Nullable()
    java.lang.String strIngredient6, @org.jetbrains.annotations.Nullable()
    java.lang.String strIngredient7, @org.jetbrains.annotations.Nullable()
    java.lang.String strIngredient8, @org.jetbrains.annotations.Nullable()
    java.lang.String strIngredient9, @org.jetbrains.annotations.Nullable()
    java.lang.String strIngredient10, @org.jetbrains.annotations.Nullable()
    java.lang.String strMeasure1, @org.jetbrains.annotations.Nullable()
    java.lang.String strMeasure2, @org.jetbrains.annotations.Nullable()
    java.lang.String strMeasure3, @org.jetbrains.annotations.Nullable()
    java.lang.String strMeasure4, @org.jetbrains.annotations.Nullable()
    java.lang.String strMeasure5, @org.jetbrains.annotations.Nullable()
    java.lang.String strMeasure6, @org.jetbrains.annotations.Nullable()
    java.lang.String strMeasure7, @org.jetbrains.annotations.Nullable()
    java.lang.String strMeasure8, @org.jetbrains.annotations.Nullable()
    java.lang.String strMeasure9, @org.jetbrains.annotations.Nullable()
    java.lang.String strMeasure10) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getIdMeal() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getStrMeal() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getStrCategory() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getStrArea() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getStrInstructions() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getStrMealThumb() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getStrTags() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getStrYoutube() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getStrIngredient1() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getStrIngredient2() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getStrIngredient3() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getStrIngredient4() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getStrIngredient5() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getStrIngredient6() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getStrIngredient7() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getStrIngredient8() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getStrIngredient9() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getStrIngredient10() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getStrMeasure1() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getStrMeasure2() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getStrMeasure3() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getStrMeasure4() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getStrMeasure5() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getStrMeasure6() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getStrMeasure7() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getStrMeasure8() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getStrMeasure9() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getStrMeasure10() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> getIngredientList() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component1() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component10() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component11() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component12() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component13() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component14() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component15() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component16() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component17() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component18() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component19() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component2() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component20() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component21() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component22() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component23() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component24() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component25() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component26() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component27() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component28() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component3() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component4() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component5() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component6() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component7() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component8() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.diana.resepapp.data.remote.model.Meal copy(@org.jetbrains.annotations.NotNull()
    java.lang.String idMeal, @org.jetbrains.annotations.NotNull()
    java.lang.String strMeal, @org.jetbrains.annotations.Nullable()
    java.lang.String strCategory, @org.jetbrains.annotations.Nullable()
    java.lang.String strArea, @org.jetbrains.annotations.Nullable()
    java.lang.String strInstructions, @org.jetbrains.annotations.Nullable()
    java.lang.String strMealThumb, @org.jetbrains.annotations.Nullable()
    java.lang.String strTags, @org.jetbrains.annotations.Nullable()
    java.lang.String strYoutube, @org.jetbrains.annotations.Nullable()
    java.lang.String strIngredient1, @org.jetbrains.annotations.Nullable()
    java.lang.String strIngredient2, @org.jetbrains.annotations.Nullable()
    java.lang.String strIngredient3, @org.jetbrains.annotations.Nullable()
    java.lang.String strIngredient4, @org.jetbrains.annotations.Nullable()
    java.lang.String strIngredient5, @org.jetbrains.annotations.Nullable()
    java.lang.String strIngredient6, @org.jetbrains.annotations.Nullable()
    java.lang.String strIngredient7, @org.jetbrains.annotations.Nullable()
    java.lang.String strIngredient8, @org.jetbrains.annotations.Nullable()
    java.lang.String strIngredient9, @org.jetbrains.annotations.Nullable()
    java.lang.String strIngredient10, @org.jetbrains.annotations.Nullable()
    java.lang.String strMeasure1, @org.jetbrains.annotations.Nullable()
    java.lang.String strMeasure2, @org.jetbrains.annotations.Nullable()
    java.lang.String strMeasure3, @org.jetbrains.annotations.Nullable()
    java.lang.String strMeasure4, @org.jetbrains.annotations.Nullable()
    java.lang.String strMeasure5, @org.jetbrains.annotations.Nullable()
    java.lang.String strMeasure6, @org.jetbrains.annotations.Nullable()
    java.lang.String strMeasure7, @org.jetbrains.annotations.Nullable()
    java.lang.String strMeasure8, @org.jetbrains.annotations.Nullable()
    java.lang.String strMeasure9, @org.jetbrains.annotations.Nullable()
    java.lang.String strMeasure10) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}
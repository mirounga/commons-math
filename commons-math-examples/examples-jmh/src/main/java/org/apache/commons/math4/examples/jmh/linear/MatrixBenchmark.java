/*
 * Licensed to the Apache Software Foundation (ASF) under one or more
 * contributor license agreements.  See the NOTICE file distributed with
 * this work for additional information regarding copyright ownership.
 * The ASF licenses this file to You under the Apache License, Version 2.0
 * (the "License"); you may not use this file except in compliance with
 * the License.  You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.apache.commons.math4.examples.jmh.linear;

import org.apache.commons.math4.legacy.linear.Array2DRowRealMatrix;
import org.apache.commons.math4.legacy.linear.BlockRealMatrix;
import org.apache.commons.math4.legacy.linear.RealMatrix;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Fork;
import org.openjdk.jmh.annotations.Measurement;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Param;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.Warmup;

import java.util.Random;
import java.util.concurrent.TimeUnit;

/**
 * Benchmark for matrix multiplication.
 */
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.MILLISECONDS)
@Warmup(iterations = 5, time = 1)
@Measurement(iterations = 5, time = 1)
@Fork(1)
@State(Scope.Benchmark)
public class MatrixBenchmark {

    /** The size of the matrix. */
    @Param({"128", "512", "1024", "100", "500", "1000"})
    private int size;

    /** Random generator. Initialized with a fixed seed for reproducibility. */
    private final Random random = new Random(12345L);

    /** First Array2DRowRealMatrix. */
    private Array2DRowRealMatrix arrayMatrix1;
    /** Second Array2DRowRealMatrix. */
    private Array2DRowRealMatrix arrayMatrix2;
    /** First BlockRealMatrix. */
    private BlockRealMatrix blockMatrix1;
    /** Second BlockRealMatrix. */
    private BlockRealMatrix blockMatrix2;

    /**
     * Setup matrices.
     */
    @Setup
    public void setup() {
        double[][] data1 = createRandomData(size, size);
        double[][] data2 = createRandomData(size, size);

        arrayMatrix1 = new Array2DRowRealMatrix(data1);
        arrayMatrix2 = new Array2DRowRealMatrix(data2);

        blockMatrix1 = new BlockRealMatrix(data1);
        blockMatrix2 = new BlockRealMatrix(data2);
    }

    private double[][] createRandomData(int rows, int cols) {
        double[][] data = new double[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                data[i][j] = random.nextDouble();
            }
        }
        return data;
    }

    /**
     * Benchmark for Array2DRowRealMatrix multiplication.
     *
     * @return the result matrix
     */
    @Benchmark
    public RealMatrix arrayMultiply() {
        return arrayMatrix1.multiply(arrayMatrix2);
    }

    /**
     * Benchmark for BlockRealMatrix multiplication.
     *
     * @return the result matrix
     */
    @Benchmark
    public RealMatrix blockMultiply() {
        return blockMatrix1.multiply(blockMatrix2);
    }
}

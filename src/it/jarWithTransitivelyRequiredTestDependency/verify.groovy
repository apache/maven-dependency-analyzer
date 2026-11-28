/*
 * Licensed to the Apache Software Foundation (ASF) under one
 * or more contributor license agreements.  See the NOTICE file
 * distributed with this work for additional information
 * regarding copyright ownership.  The ASF licenses this file
 * to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License.  You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied.  See the License for the
 * specific language governing permissions and limitations
 * under the License.
 */

def compileAnalysis = new File(basedir, 'compile-consumer/target/analysis.txt').text
def runtimeAnalysis = new File(basedir, 'runtime-consumer/target/analysis.txt').text

def expectedCompileAnalysis = '''
UsedDeclaredArtifacts:
 org.apache.maven.shared.dependency-analyzer.tests:transitive-provider:jar:1.0:compile
 org.apache.maven.shared.dependency-analyzer.tests:fixture-test:jar:1.0:compile

UsedUndeclaredArtifactsWithClasses:

UnusedDeclaredArtifacts:

TestArtifactsWithNonTestScope:
'''

def expectedRuntimeAnalysis = '''
UsedDeclaredArtifacts:
 org.apache.maven.shared.dependency-analyzer.tests:fixture-test:jar:1.0:compile

UsedUndeclaredArtifactsWithClasses:

UnusedDeclaredArtifacts:
 org.apache.maven.shared.dependency-analyzer.tests:transitive-provider:jar:1.0:runtime

TestArtifactsWithNonTestScope:
'''

assert compileAnalysis == expectedCompileAnalysis
assert runtimeAnalysis == expectedRuntimeAnalysis

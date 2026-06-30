/*
 * Copyright 2026 StepiaLab.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.stepia;

/**
 * State model reflecting {@code Step} lifecycle.
 *
 * <p>Acceptable state transitions:</p>
 * <ul>
 *     <li>
 *         {@code CREATED} -> {@code EXECUTING} -> {@code COMPLETED}
 *     </li>
 *     <li>
 *         {@code CREATED} -> {@code COMPLETED}(when current step skipped or blocked due to previous step)
 *     </li>
 * </ul>
 */
public enum StepState {
    CREATED,
    EXECUTING,
    COMPLETED
}
